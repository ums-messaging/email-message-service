package com.message.email.domain.job;

import com.message.email.adaptor.out.persistence.jpa.entity.EmailSendJobEntity;
import com.message.email.common.code.send.EmailSendStatusCode;
import com.message.email.application.requests.command.SendRequestCommand;

import java.time.LocalDateTime;

public record EmailSendJob(
    Long id,
    Long sendRequestId,
    Long messageId,
    String customerId,
    String customerKey,
    EmailSendStatusCode state,
    String from,
    String fromName,
    LocalDateTime createdAt,
    LocalDateTime sendStartedAt,
    LocalDateTime sendEndedAt
) {
    public static EmailSendJob of(SendRequestCommand command) {
        return new EmailSendJob(
                null,
                command.requestId(),
                command.messageId(),
                command.customerId(),
                command.customerKey(),
                EmailSendStatusCode.CREATE,
                command.sender().from(),
                command.sender().fromName(),
                null,
                null,
                LocalDateTime.now()
        );
    }

    public EmailSendJobEntity toEntity() {
        return EmailSendJobEntity.fromDomain(this);
    }
    public static EmailSendJob fromEntity(EmailSendJobEntity entity) {
        return new EmailSendJob(
                entity.getId(),
                entity.getSendRequestId(),
                entity.getMessage().getId(),
                entity.getCustomerId(),
                entity.getCustomerKey(),
                EmailSendStatusCode.valueOf(entity.getStatus()),
                entity.getFrom(),
                entity.getFromName(),
                entity.getCreatedAt(),
                entity.getSendStartedAt(),
                entity.getSendEndedAt()
        );
    }

    public Sender sender() {
        return new Sender(from, fromName);
    }

    public boolean isSending() {
        return this.state == EmailSendStatusCode.SENDING || this.state == EmailSendStatusCode.CREATE;
    }
}
