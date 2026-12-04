package com.message.email.domain.group;

import com.message.email.common.code.group.JobGroupEventType;

public record JobGroupResult(
        JobGroupEventType eventType,
        String resultCode,
        String resultMessage,
        String[] args
) {

    public static JobGroupResult of(JobGroupEventType eventType) {
        return new JobGroupResult(
                eventType,
                "SUCCESS",
                null,
                new String[]{}
        );
    }

    public static JobGroupResult of(JobGroupEventType eventType, String errorMessage, String... args) {
        return new JobGroupResult(eventType, "ERROR", errorMessage, args);
    }
}
