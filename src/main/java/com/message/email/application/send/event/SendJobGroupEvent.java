package com.message.email.application.send.event;

import com.message.email.common.code.group.JobGroupEventType;

public record SendJobGroupEvent(
    Long jobId,
    JobGroupEventType eventType
) {
}
