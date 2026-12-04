package com.message.email.application.group;

import com.message.email.adaptor.in.queue.kafka.payload.SendRequestPayload;
import com.message.email.application.send.job.model.SendReceiverList;
import com.message.email.application.send.receiver.JobGroupMessageCreateService;
import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.group.SendJobGroupRepository;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.target.Receiver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SendJobGroupCreateService {
    private final SendJobGroupRepository repository;
    private final JobGroupMessageCreateService createService;

    @Transactional
    public SendReceiverList createJobGroup(EmailSendJob sendJob, SendRequestPayload payload) {
        SendJobGroup jobGroup = SendJobGroup.of(sendJob.id(), payload);
        Long jobId = sendJob.id();
        SendJobGroup savedJobGroup = repository.save(jobId, jobGroup);
        List<Receiver> receivers = createService.createGroupItems(savedJobGroup, payload.targetList());
        return SendReceiverList.of(savedJobGroup, receivers);
    }
}
