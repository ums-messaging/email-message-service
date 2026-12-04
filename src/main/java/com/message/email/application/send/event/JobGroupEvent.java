package com.message.email.application.send.event;

import com.message.email.common.code.group.JobGroupEventType;
import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.job.EmailSendJob;

public record JobGroupEvent(
    EmailSendJob sendJob,
    JobGroupEventType eventType,
    SendJobGroup group
)  {
    public static JobGroupEvent of(EmailSendJob sendJob, JobGroupEventType eventType, SendJobGroup group) {
        return new JobGroupEvent(
                sendJob,
                eventType,
                group
        );
    }
}
