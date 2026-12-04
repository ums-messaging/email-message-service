package com.message.email.domain.target;

import com.message.email.adaptor.out.persistence.jpa.entity.SendTargetResultEntity;
import com.message.email.adaptor.out.smtp.model.EmailSmtpResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class SendTargetResult {
    private Long id;
    private Long jobId;
    private Long groupId;
    private String email;
    private String sendStep;
    private String resultCode;
    private String resultMessage;
    private LocalDateTime sentAt;

    private SendTargetResult(Receiver receiver) {
        this.id = receiver.id();
        this.groupId = receiver.group().id();
        this.email = receiver.email();
        this.jobId = receiver.group().jobId();
        this.sentAt = LocalDateTime.now();
    }

    public SendTargetResult(SendTargetResultEntity entity) {
        this.id = entity.getId();
        this.groupId = entity.getGroup().getGroupId();
        this.email = entity.getEmail();
        this.sendStep = entity.getSendStep();
        this.resultCode = entity.getResultCode();
        this.resultMessage = entity.getResultMessage();
        this.sentAt = entity.getSentAt();
    }

    public static SendTargetResult of(Receiver receiver, EmailSmtpResponse response) {
        SendTargetResult result = new SendTargetResult(receiver);
        result.assignResultMessage(response);
        return result;
    }

    public static SendTargetResult fromEntity(SendTargetResultEntity entity) {
        return new SendTargetResult(entity);
    }

    private void assignResultMessage(EmailSmtpResponse response) {
        this.sendStep = response.commandType().code();
        this.resultMessage = response.resultMessage();
        this.resultCode = String.valueOf(response.resultCode());
    }
    public SendTargetResultEntity toEntity() {
        return SendTargetResultEntity.fromDomain(this);
    }
}
