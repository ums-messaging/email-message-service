package com.message.email.domain.group.state;

import com.message.email.common.code.group.JobGroupStatus;

public record JobGroupStatusContext(
        JobGroupStatus status,
        String resultMessage
) {
    public static JobGroupStatusContext of(JobGroupStatus status, String errorMessage) {
        return new JobGroupStatusContext(status, errorMessage);
    }
}
