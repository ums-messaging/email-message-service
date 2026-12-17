package com.message.email.application.send.job;

import com.message.email.adaptor.in.config.SendJobConfigProvider;
import com.message.email.adaptor.in.queue.kafka.payload.SendJobPayload;
import com.message.email.adaptor.in.rest.job.request.EmailSendJobRequest;
import com.message.email.application.requests.command.SendRequestCommand;
import com.message.email.application.requests.result.SendRequestSaveResult;
import com.message.email.application.send.job.config.SendJobConfig;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.requests.EmailSendJobRepository;
import com.message.email.domain.job.Sender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class SendJobCreateService {
    private final SendJobConfigProvider provider;
    private final EmailSendJobRepository repository;

    @Transactional
    public SendRequestSaveResult request(EmailSendJobRequest request) {
        SendJobConfig config = provider.loadSendJobConfig();
        SendRequestCommand command = SendRequestCommand.of(request, new Sender("admin", "admin@test.com"));
        EmailSendJob sendRequest = EmailSendJob.of(command);
        EmailSendJob saved = repository.save(sendRequest);
        return SendRequestSaveResult.of(saved, config);
    }

    @Transactional
    public SendRequestSaveResult create(SendJobPayload payload) {
        SendJobConfig config = provider.loadSendJobConfig();
        SendRequestCommand command = SendRequestCommand.of(payload, new Sender("admin", "admin@test.com"));
        EmailSendJob sendRequest = EmailSendJob.of(command);
        EmailSendJob saved = repository.save(sendRequest);
        return SendRequestSaveResult.of(saved, config);
    }
}
