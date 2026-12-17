package com.message.email.adaptor.out.scheduler;

import com.message.email.adaptor.out.queue.kafka.SendTargetResultUploadKafkaDispatcher;
import com.message.email.domain.outbox.SendOutboxEvent;
import com.message.email.domain.outbox.SendOutboxEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.support.SendResult;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
@RequiredArgsConstructor
public class SendResultUploadScheduler {
    private final SendTargetResultUploadKafkaDispatcher dispatcher;
    private final SendOutboxEventRepository repository;

    @Scheduled(fixedDelay = 1000)
    public void schedule() {
        List<SendOutboxEvent> events = repository.findByStatus("READY");
        events.stream()
                .forEach(v -> {
                    CompletableFuture<SendResult<String, Object>> future = dispatcher.publish(v);
                    future.whenComplete(io.opentelemetry.context.Context.current().wrapConsumer((result, ex) -> {
                        if(ex != null) {
                            if(v.retryCount() < 3) {
                                repository.incrementRetryCount(v);
                            } else {
                                repository.updateStatus(v, "ERROR");
                            }
                        } else {
                            repository.updateStatus(v, "PUBLISHED");
                        }
                    }));
                });
    }
}
