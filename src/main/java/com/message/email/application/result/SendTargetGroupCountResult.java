package com.message.email.application.result;


public record SendTargetGroupCountResult(
        Long sendRequestId,
        Long groupId,
        String status,
        long count
) {
}
