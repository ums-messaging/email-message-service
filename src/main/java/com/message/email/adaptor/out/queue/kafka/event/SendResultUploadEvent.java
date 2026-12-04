package com.message.email.adaptor.out.queue.kafka.event;

import com.message.email.adaptor.out.persistence.querydsl.dto.SendTargetResultGroupDto;
import com.message.email.common.code.send.SendResultCode;

import java.util.Map;
import java.util.Optional;

public record SendResultUploadEvent(
        Long requestId,
        Long successCount,
        Long failCount
) {
    public static SendResultUploadEvent of(Long requestId, Map<String, SendTargetResultGroupDto> resultMap) {
        Long successCount = Optional.ofNullable(resultMap.get(SendResultCode.SUCCESS.code()))
                .map(v -> v.count())
                .orElseGet(() -> 0L);
        Long failCount = Optional.ofNullable(resultMap.get(SendResultCode.FAIL.code()))
                .map(v -> v.count())
                .orElseGet(() -> 0L);
        return new SendResultUploadEvent(
                requestId,
                successCount,
                failCount
        );
    }
}
