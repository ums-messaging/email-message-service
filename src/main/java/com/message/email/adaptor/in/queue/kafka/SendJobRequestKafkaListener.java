package com.message.email.adaptor.in.queue.kafka;

import com.message.email.adaptor.in.queue.kafka.payload.SendJobPayload;
import com.message.email.application.exception.BusinessException;

import com.message.email.application.send.job.SendJobCreateService;
import com.message.email.common.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;


@Component
@Slf4j
@RequiredArgsConstructor
public class SendJobRequestKafkaListener {
    private final SendJobCreateService createService;

    @KafkaListener(
            topics = "email-send-job-request",
            groupId = "email-job-upload-consumer",
            containerFactory = "emailSendListenerFactory"
    )
    public void listen(String json, Acknowledgment ack) {
        SendJobPayload payload = JsonUtil.toObject(json, SendJobPayload.class);
        createService.create(payload);
        try {
            ack.acknowledge();
        } catch (BusinessException e) {
            log.error("business.error = ", e);
            ack.acknowledge();
        } catch (Exception e) {
            if(e.getMessage().length() > 1000) {
                log.error("server.error = {}", e.getMessage().substring(0, 999));
            } else {
                log.error("server.error = {}", e.getMessage());
            }
            ack.acknowledge();
        }
    }
}