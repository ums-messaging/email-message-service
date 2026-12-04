package com.message.email.application.send.job.worker;

import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;

@Component
public class EmailDomainSendTaskFactory {
    private final Map<String, ThreadPoolTaskExecutor> executors =
            new ConcurrentHashMap<>();

    public ThreadPoolTaskExecutor getExecutor(String domain) {
        return executors.computeIfAbsent(domain, this::createExecutor);
    }
    private ThreadPoolTaskExecutor createExecutor(String domain) {
        int concurrency = getConcurrency(domain);

        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(concurrency);
        executor.setMaxPoolSize(concurrency);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("send-" + domain + "-");
        executor.setRejectedExecutionHandler(
                new ThreadPoolExecutor.CallerRunsPolicy()
        );
        executor.initialize();
        return executor;
    }

    private int getConcurrency(String domain) {
        return switch (domain) {
            case "gmail.com" -> 5;
            case "naver.com" -> 3;
            case "daum.net" -> 2;
            default -> 3;
        };
    }
}
