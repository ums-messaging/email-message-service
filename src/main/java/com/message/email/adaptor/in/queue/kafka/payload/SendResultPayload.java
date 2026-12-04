package com.message.email.adaptor.in.queue.kafka.payload;

import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.target.SendTargetResult;

public record SendResultPayload(
    Long sendRequestId,
    Long groupId,
    String groupKey,
    String contact,
    String sendStep,
    String resultCode,
    String resultMessage
) {
    public static SendResultPayload of(Long sendRequestId, SendJobGroup group, SendTargetResult result) {
        return new SendResultPayload(
                sendRequestId,
                group.groupId(),
                group.groupKey(),
                result.getEmail(),
                result.getSendStep(),
                result.getResultCode(),
                result.getResultMessage()
        );
    }
}
