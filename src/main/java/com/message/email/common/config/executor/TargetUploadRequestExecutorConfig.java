package com.message.email.common.config.executor;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
@RequiredArgsConstructor
public class TargetUploadRequestExecutorConfig {

    @Bean(name = "targetUploadRequestExecutor")
    public ThreadPoolTaskExecutor targetUploadRequestExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(10);        // 워크로드에 맞게 조정
        executor.setMaxPoolSize(20);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("target-upload-request-");
        executor.initialize();
        return executor;
    }
}
