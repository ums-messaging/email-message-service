package com.message.email.adaptor.out.queue.kafka;

import com.message.email.domain.outbox.SendOutboxEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
public class SendTargetResultUploadKafkaDispatcher {
    private final KafkaTemplate<String, Object> template;

    public SendTargetResultUploadKafkaDispatcher(
            @Qualifier("kafkaTemplate") KafkaTemplate<String, Object> template) {
        this.template = template;
    }

    public CompletableFuture<SendResult<String, Object>> publish(SendOutboxEvent event) {
        CompletableFuture<SendResult<String, Object>> sendResult =
                template.send(event.topic(), event.partitionKey(), event.payload());
        sendResult.whenComplete(io.opentelemetry.context.Context.current().wrapConsumer((r, ex) -> {
            if(ex != null) {
            }
        }));
        return sendResult;
    }
}
