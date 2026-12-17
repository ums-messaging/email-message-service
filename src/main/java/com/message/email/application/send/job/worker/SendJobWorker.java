package com.message.email.application.send.job.worker;

import com.message.email.application.send.job.handler.SendMessageHandler;
import com.message.email.application.send.job.model.SendReceiverList;
import com.message.email.application.send.job.model.MessageSendData;
import com.message.email.application.send.manager.SendManager;
import com.message.email.application.send.mime.model.MimeMessage;
import com.message.email.common.code.group.JobGroupEventType;
import com.message.email.common.util.FileUtil;
import com.message.email.domain.group.JobGroupResult;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.requests.EmailSendJobRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Slf4j
@Component
public class SendJobWorker {
    private final EmailSendJobRepository repository;
    private final SendMessageHandler handler;
    private final SendManager sendManager;

    public SendJobWorker(EmailSendJobRepository repository,
                         SendMessageHandler handler, SendManager sendManager) {
        this.repository = repository;
        this.handler = handler;
        this.sendManager = sendManager;
    }

    public void work(Long jobId, MessageSendData sendData, SendReceiverList receivers) {
        log.info("[{}] job.worker.start", receivers.jobGroup().groupId());
        EmailSendJob sendJob = repository.findById(jobId).orElseThrow();
        Path templateDir = FileUtil.createTempFile("template", ".html");
        MimeMessage mimeMessage = handler.executeHandler(templateDir, sendJob, sendData);
        sendManager.send(mimeMessage, receivers);
    }
}
