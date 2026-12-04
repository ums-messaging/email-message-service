package com.message.email.application.send.event;

import com.message.email.common.code.group.JobGroupEventType;
import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.outbox.SendOutboxEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class JobGroupEventFactory {
    private final List<JobGroupEventPayloadAssembler> assemblers;

    public List<SendOutboxEvent> create(JobGroupEventType eventType, EmailSendJob job, SendJobGroup group) {
        JobGroupEventPayloadAssembler assembler = assemblers.stream()
                .filter(v -> v.supports(eventType))
                .findFirst()
                .orElseThrow();
        return assembler.createOutboxEvent(job, group);
    }
}
