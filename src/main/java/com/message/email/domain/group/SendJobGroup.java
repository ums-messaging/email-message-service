package com.message.email.domain.group;


import com.message.email.adaptor.in.queue.kafka.payload.SendRequestPayload;
import com.message.email.adaptor.out.persistence.jpa.entity.SendJobGroupEntity;
import com.message.email.common.code.event.SendOutboxEventType;
import com.message.email.common.code.group.JobGroupEventType;
import com.message.email.common.code.group.JobGroupStatus;
import com.message.email.domain.exception.SendJobGroupDomainException;
import com.message.email.domain.exception.code.SendJobGroupErrorCode;
import com.message.email.domain.group.state.JobGroupStatusContext;
import com.message.email.domain.group.state.JobGroupCompleteState;
import com.message.email.domain.group.state.JobGroupState;
import com.message.email.domain.outbox.SendOutboxEvent;
import com.message.email.domain.status.StatusState;

public record SendJobGroup(
        Long id,
        Long jobId,
        Long groupId,
        String groupKey,
        JobGroupStatus state,
        String resultCode,
        String resultMessage,
        Integer totalCount,
        Integer successCount,
        Integer failCount
) {
    public static SendJobGroup of(Long jobId, SendRequestPayload payload) {
        return new SendJobGroup(
                null,
                jobId,
                payload.groupId(),
                payload.groupKey(),
                JobGroupStatus.REQUEST,
                null,
                null,
                payload.targetList().size(),
                0,
                0
        );
    }

    public static SendJobGroup fromEntity(SendJobGroupEntity entity) {
        return new SendJobGroup(
                entity.getId(),
                entity.getSendJob().getId(),
                entity.getGroupId(),
                entity.getGroupKey(),
                JobGroupStatus.valueOf(entity.getStatus()),
                entity.getResultCode(),
                entity.getResultMessage(),
                entity.getTotalCount(),
                entity.getSuccessCount(),
                entity.getFailCount()
        );
    }

    public SendJobGroupEntity toEntity() {
        return SendJobGroupEntity.fromDomain(this);
    }


    public String replaceResultMessage(String resultMessage, String... args) {
        return String.format(resultMessage, args);
    }

    public JobGroupStatusContext changeStateOnEventType(JobGroupEventType eventType) {
        JobGroupState state = this.state.createStatus();
        JobGroupStatusContext changeStatus;
        switch (eventType) {
            case SEND_COMPLETED -> {
                changeStatus = state.changeState(new JobGroupCompleteState());
                return changeStatus;
            }
        }
        StatusState toState = eventType.stateType().createStatus();
        String from = state.getCurrentCode().description();
        String to = toState.getCurrentCode().description();
        throw SendJobGroupDomainException.of(
                SendJobGroupErrorCode.NOT_AVAILABLE_CHANGE_STATE, from, to);
    }

    public JobGroupStatusContext changeErrorState(String errorMessage) {
        return JobGroupStatusContext.of(JobGroupStatus.ERROR, errorMessage);
    }

    public SendOutboxEvent createSendEventBox(SendOutboxEventType eventType, String topic, String payload) {
        return SendOutboxEvent.of(
                this.id,
                eventType,
                topic,
                String.valueOf(this.groupId),
                payload
        );
    }
}
