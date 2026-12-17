package com.message.email.application.send.manager;

import com.message.email.adaptor.out.smtp.SmtpAgent;
import com.message.email.adaptor.out.smtp.model.SmtpSessionInfo;
import com.message.email.adaptor.out.smtp.session.SmtpSessionFactory;
import com.message.email.application.send.job.SendJobEventPublisher;
import com.message.email.application.send.job.worker.EmailDomainSendTaskFactory;
import com.message.email.application.send.mime.model.MimeMessage;
import com.message.email.application.send.job.model.SendReceiverList;
import com.message.email.common.code.group.JobGroupEventType;
import com.message.email.common.util.FileUtil;
import com.message.email.domain.group.SendJobGroup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;


@Slf4j
@Component
@RequiredArgsConstructor
public class SendManager {
    private final SendJobEventPublisher publisher;
    private final EmailDomainSendTaskFactory taskFactory;
    private final SmtpSessionFactory sessionFactory;
    private final SmtpAgent smtpAgent;

    public CompletableFuture<Void> send(MimeMessage mimeMessage, SendReceiverList receivers)  {
        log.info("[{}] send.manager.start", receivers.jobGroup().groupId());
        SendJobGroup jobGroup = receivers.jobGroup();
        ThreadPoolTaskExecutor executor = taskFactory.getExecutor(jobGroup.groupKey());
        return CompletableFuture.runAsync(() -> {
            SmtpSessionInfo session = sessionFactory.getSession(jobGroup.groupKey());
            try {
                receivers.receivers().stream()
                        .map(receiver -> smtpAgent.send(session, mimeMessage, receiver))
                        .toList();
                publisher.publish(JobGroupEventType.SEND_COMPLETED, jobGroup);
            } finally {
                FileUtil.deleteFile(mimeMessage.templateDir());
                sessionFactory.close(session);
            }
        }, executor);
    }
}

