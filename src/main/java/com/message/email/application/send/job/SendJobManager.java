package com.message.email.application.send.job;

import com.message.email.application.message.factory.MessageSendDataFactory;
import com.message.email.application.message.security.model.MessageFactoryContext;
import com.message.email.application.requests.result.SendRequestQueryResult;
import com.message.email.application.send.job.model.MessageSendData;
import com.message.email.application.send.job.model.SendReceiverList;
import com.message.email.application.send.job.worker.SendJobWorker;
import com.message.email.domain.group.SendJobGroup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SendJobManager {
    private final MessageSendDataFactory messageFactory;
    private final SendJobWorker worker;

    public SendJobGroup send(SendRequestQueryResult queryResult, SendReceiverList receivers) {
        log.info("[{}] job.manager.start", receivers.jobGroup().groupId());
        MessageFactoryContext context = MessageFactoryContext.of(queryResult);
        MessageSendData sendData = messageFactory.create(context);
        worker.work(queryResult.sendJob().id(), sendData, receivers);
        return receivers.jobGroup();
    }
}
