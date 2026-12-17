package com.message.email.application.send.job;

import com.message.email.adaptor.in.queue.kafka.payload.JobGroupPayload;
import com.message.email.application.exception.EmailSendRequestException;
import com.message.email.application.exception.code.EmailSendRequestErrorCode;
import com.message.email.application.requests.result.SendRequestQueryResult;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.requests.EmailSendJobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailSendRequestSendService {
    private final EmailSendJobRepository repository;


    @Transactional
    public SendRequestQueryResult findSendRequest(JobGroupPayload payload) {
        log.info("send_request_id = {}", payload.sendRequestId());
        SendRequestQueryResult result = repository.findByIdForSendRequest(payload.sendRequestId()).orElseThrow();
        EmailSendJob sendJob = result.sendJob();

        if(!sendJob.isSending()) {
            throw EmailSendRequestException.of(EmailSendRequestErrorCode.NOT_AVAILABLE_SEND_REQUEST, sendJob.state().description());
        }
        return result;
    }
}
