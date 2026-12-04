package com.message.email.application.send.job;

import com.message.email.application.send.event.JobGroupEvent;
import com.message.email.common.code.group.JobGroupEventType;
import com.message.email.domain.exception.DomainException;
import com.message.email.domain.exception.SendJobGroupDomainException;
import com.message.email.domain.exception.code.SendJobGroupErrorCode;
import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.group.SendJobGroupRepository;
import com.message.email.domain.group.state.JobGroupStatusContext;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.requests.EmailSendJobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class SendJobEventPublisher {
    private final EmailSendJobRepository jobRepository;
    private final SendJobGroupRepository repository;
    private final ApplicationEventPublisher publisher;

    @Transactional
    public void publish(JobGroupEventType eventType, SendJobGroup jobGroup) {
        Long jobId = jobGroup.jobId();
        EmailSendJob sendJob = jobRepository.findById(jobId).orElseThrow();
        JobGroupStatusContext context;
        try {
            context = jobGroup.changeStateOnEventType(eventType);
        } catch (DomainException e) {
            context = jobGroup.changeErrorState(e.getErrorMessage());
        }
        repository.updateStateAndResult(jobGroup.id(), context.status(), context.resultMessage());
        publisher.publishEvent(JobGroupEvent.of(sendJob, eventType, jobGroup));
    }
}
