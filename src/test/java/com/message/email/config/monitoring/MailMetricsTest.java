package com.message.email.config.monitoring;

import io.micrometer.prometheusmetrics.*;
import org.junit.jupiter.api.Test;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import static org.assertj.core.api.Assertions.assertThat;

class MailMetricsTest {
    @Test void sessionAndExecutor() throws Exception {
        var registry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);
        var mail = new MailMetrics(registry);
        var group = mail.group("unknown.test");
        assertThat(mail.group("another.test")).isSameAs(group);
        group.initialized(1, 1);
        var queue = new java.util.concurrent.LinkedBlockingQueue<String>();
        queue.offer("mock");
        var value = group.take(queue);
        assertThat(registry.get("ums.smtp.active").gauge().value()).isEqualTo(1);
        queue.offer(value);
        group.returned();
        assertThat(registry.get("ums.smtp.idle").gauge().value()).isEqualTo(1);
        var executor = new ThreadPoolTaskExecutor();
        executor.initialize();
        try {
            group.register(executor);
            assertThat(registry.scrape()).contains("executor_active_threads", "executor_completed_tasks_total",
                "ums_smtp_acquire_seconds_count", "send-other").doesNotContain("unknown.test");
        } finally { executor.shutdown(); }
    }
}