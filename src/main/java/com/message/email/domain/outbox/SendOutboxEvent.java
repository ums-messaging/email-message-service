package com.message.email.domain.outbox;

import com.github.f4b6a3.tsid.TsidCreator;
import com.message.email.adaptor.out.persistence.jpa.entity.SendOutboxEventEventEntity;
import com.message.email.adaptor.out.scheduler.JobGroupEventPublishResult;
import com.message.email.common.code.event.SendOutboxEventType;

import java.time.LocalDateTime;

public record SendOutboxEvent(
        Long id,
        Long aggregateId,
        SendOutboxEventType eventType,
        int retryCount,
        String topic,
        String partitionKey,
        String payload,
        String status,
        LocalDateTime publishedAt,
        LocalDateTime createdAt
) {
    public static SendOutboxEvent of(
            Long aggregateId,
            SendOutboxEventType eventType,
            String topic,
            String partitionKey,
            String payload
    ) {
        return new SendOutboxEvent(
                TsidCreator.getTsid().toLong(),
                aggregateId,
                eventType,
                0,
                topic,
                partitionKey,
                payload,
                "READY",
                LocalDateTime.now(),
                null
        );
    }

    public SendOutboxEventEventEntity toEntity() {
        return SendOutboxEventEventEntity.fromDomain(this);
    }

    public static SendOutboxEvent fromEntity(SendOutboxEventEventEntity entity) {
        return new SendOutboxEvent(
           entity.getId(),
           entity.getAggregateId(),
           SendOutboxEventType.valueOf(entity.getEventType()),
                entity.getRetryCount(),
                entity.getTopic(),
                entity.getPartitionKey(),
                entity.getPayload(),
                entity.getStatus(),
                entity.getPublishedAt(),
                entity.getCreatedAt()
        );
    }

    public JobGroupEventPublishResult incrementRetryCount() {
        return new JobGroupEventPublishResult(id, "READY", this.retryCount+1);
    }

    public JobGroupEventPublishResult changeStateToError() {
        return new JobGroupEventPublishResult(id, "ERROR", this.retryCount);
    }

    public JobGroupEventPublishResult publishedEvent() {
        return new JobGroupEventPublishResult(id, "PUBLISHED", this.retryCount);
    }
}
