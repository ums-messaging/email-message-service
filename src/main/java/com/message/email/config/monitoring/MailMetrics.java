package com.message.email.config.monitoring;

import io.micrometer.core.instrument.*;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.ToDoubleFunction;

@Component
public class MailMetrics {
    private final Map<String, Group> groups = new ConcurrentHashMap<>();
    private final MeterRegistry registry;

    public MailMetrics(MeterRegistry registry) { this.registry = registry; }

    public Group group(String domain) {
        String key = switch (domain) {
            case "gmail.com", "naver.com", "daum.net" -> domain;
            default -> "other";
        };
        return groups.computeIfAbsent(key, k -> new Group(registry, k));
    }

    public static final class Group {
        private final ConcurrentLinkedQueue<ThreadPoolExecutor> pools = new ConcurrentLinkedQueue<>();
        private final AtomicInteger pending = new AtomicInteger();
        private final AtomicInteger active = new AtomicInteger();
        private final AtomicInteger created = new AtomicInteger();
        private final AtomicInteger configured = new AtomicInteger();
        private final Counter returned, interrupted, failed;
        private final Timer acquire;
        private final String name;
        private final MeterRegistry registry;

        Group(MeterRegistry registry, String domain) {
            this.registry = registry;
            this.name = "send-" + domain;
            Tags tags = Tags.of("pool", "smtp", "domain", domain);
            registry.gauge("ums.smtp.pending", tags, pending);
            registry.gauge("ums.smtp.active", tags, active);
            registry.gauge("ums.smtp.created", tags, created);
            registry.gauge("ums.smtp.configured", tags, configured);
            registry.gauge("ums.smtp.idle", tags, this, g -> g.created.get() - g.active.get());
            returned = registry.counter("ums.smtp.returns", tags);
            interrupted = registry.counter("ums.smtp.interrupts", tags);
            failed = registry.counter("ums.smtp.creation.failures", tags);
            acquire = registry.timer("ums.smtp.acquire", tags);
            gauge("active", ThreadPoolExecutor::getActiveCount);
            gauge("pool.size", ThreadPoolExecutor::getPoolSize);
            gauge("pool.core", ThreadPoolExecutor::getCorePoolSize);
            gauge("pool.max", ThreadPoolExecutor::getMaximumPoolSize);
            gauge("queued", p -> p.getQueue().size());
            gauge("queue.remaining", p -> p.getQueue().remainingCapacity());
            FunctionCounter.builder("executor.completed", pools,
                    ps -> ps.stream().mapToLong(ThreadPoolExecutor::getCompletedTaskCount).sum())
                    .baseUnit("tasks").tag("name", name).register(registry);
        }

        private void gauge(String suffix, ToDoubleFunction<ThreadPoolExecutor> value) {
            Gauge.builder("executor." + suffix, pools, ps -> ps.stream().mapToDouble(value).sum())
                    .baseUnit(suffix.startsWith("queue") ? "tasks" : "threads")
                    .tag("name", name).register(registry);
        }

        public void register(ThreadPoolTaskExecutor executor) {
            PoolMonitoring.monitorRejections(executor, registry, name);
            pools.add(executor.getThreadPoolExecutor());
        }

        public void initialized(int size, int limit) {
            created.addAndGet(size);
            configured.addAndGet(limit);
            failed.increment(limit - size);
        }

        public <T> T take(BlockingQueue<T> queue) throws InterruptedException {
            long start = System.nanoTime();
            pending.incrementAndGet();
            try {
                T item = queue.take();
                active.incrementAndGet();
                acquire.record(System.nanoTime() - start, TimeUnit.NANOSECONDS);
                return item;
            } catch (InterruptedException ex) {
                interrupted.increment();
                throw ex;
            } finally {
                pending.decrementAndGet();
            }
        }

        public void returned() {
            active.decrementAndGet();
            returned.increment();
        }
    }
}