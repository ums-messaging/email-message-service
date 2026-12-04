package com.message.email.adaptor.out.persistence.jpa.entity;

import com.message.email.domain.outbox.SendOutboxEvent;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Persistable;

import java.time.LocalDateTime;
import java.util.Locale;

@Entity
@Table(name = "send_outbox_event",
        uniqueConstraints = {
                @UniqueConstraint(
                        name="uq_result_key",
                        columnNames = {"send_request_id", "group_id"}
                )
        })
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SendOutboxEventEventEntity implements Persistable<Long> {
    @Id
    private Long id;
    private Long aggregateId;
    private String status;
    private String eventType;
    private String topic;
    private String partitionKey;
    private String payload;
    private Integer retryCount;
    private LocalDateTime publishedAt;
    private LocalDateTime createdAt;

    @Transient
    private boolean isNew;

    public static SendOutboxEventEventEntity fromDomain(SendOutboxEvent domain){
        return new SendOutboxEventEventEntity(domain);
    }

    private SendOutboxEventEventEntity(SendOutboxEvent domain) {
        this.id = domain.id();
        this.aggregateId = domain.aggregateId();
        this.status = domain.status();
        this.eventType = domain.eventType().name();
        this.topic = domain.topic();
        this.partitionKey = domain.partitionKey();
        this.retryCount = domain.retryCount();
        this.payload = domain.payload();
        this.publishedAt = domain.publishedAt();
    }

    @Override
    public boolean isNew() {
        return this.isNew;
    }

    @PrePersist
    public void prePersist() {
        if(this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
            this.isNew = true;
            return;
        }
        this.isNew = false;
    }

    public SendOutboxEvent toDomain() {
        return SendOutboxEvent.fromEntity(this);
    }
}
