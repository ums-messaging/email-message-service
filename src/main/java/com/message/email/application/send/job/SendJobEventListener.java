package com.message.email.application.send.job;

import com.message.email.application.send.event.JobGroupEvent;
import com.message.email.application.send.event.JobGroupEventFactory;
import com.message.email.application.send.event.JobGroupEventPayloadAssembler;
import com.message.email.domain.outbox.SendOutboxEvent;
import com.message.email.domain.outbox.SendOutboxEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class SendJobEventListener {
    private final JobGroupEventFactory eventFactory;
    private final SendOutboxEventRepository eventRepository;

    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void listen(JobGroupEvent event) {
        List<SendOutboxEvent> events = eventFactory.create(event.eventType(), event.sendJob(), event.group());
        eventRepository.saveAll(events);
    }
}
