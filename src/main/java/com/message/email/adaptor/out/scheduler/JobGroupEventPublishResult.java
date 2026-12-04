package com.message.email.adaptor.out.scheduler;

public record JobGroupEventPublishResult(
        Long id,
        String status,
        int retryCount
) {

}
