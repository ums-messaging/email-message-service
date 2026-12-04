package com.message.email.application.send.event;


import com.message.email.common.code.group.JobGroupEventType;
import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.outbox.SendOutboxEvent;

import java.util.List;

public interface JobGroupEventPayloadAssembler {
    boolean supports(JobGroupEventType eventType);
    List<SendOutboxEvent> createOutboxEvent(EmailSendJob job, SendJobGroup group);
}
