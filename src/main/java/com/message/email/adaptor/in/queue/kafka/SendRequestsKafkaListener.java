package com.message.email.adaptor.in.queue.kafka;

import com.message.email.adaptor.in.queue.kafka.payload.SendRequestPayload;
import com.message.email.application.exception.BusinessException;
import com.message.email.application.group.SendJobGroupCreateService;
import com.message.email.application.send.job.EmailSendRequestSendService;
import com.message.email.application.requests.result.SendRequestQueryResult;
import com.message.email.application.send.job.SendJobEventPublisher;
import com.message.email.application.send.job.SendJobManager;
import com.message.email.application.send.job.model.SendReceiverList;
import com.message.email.common.code.group.JobGroupEventType;
import com.message.email.common.util.JsonUtil;
import com.message.email.domain.group.SendJobGroup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class SendRequestsKafkaListener {
    private final EmailSendRequestSendService queryService;
    private final SendJobGroupCreateService groupService;
    private final SendJobManager jobManager;

    @KafkaListener(
            topics = "email-send-target-request",
            groupId = "email-target-upload-consumer",
            containerFactory = "emailSendListenerFactory"
    )
    public void listen(String json, Acknowledgment ack) {
        try {
            SendRequestPayload payload = JsonUtil.toObject(json, SendRequestPayload.class);
            SendRequestQueryResult queryResult = queryService.findSendRequest(payload);
            SendReceiverList receivers = groupService.createJobGroup(queryResult.sendJob(), payload);
            jobManager.send(queryResult, receivers);
            ack.acknowledge();
        } catch (BusinessException e) {
            log.error("business.error = ", e);
            ack.acknowledge();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
