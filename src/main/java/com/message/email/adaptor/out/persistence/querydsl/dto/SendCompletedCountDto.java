package com.message.email.adaptor.out.persistence.querydsl.dto;

public record SendCompletedCountDto(
        int totalCount,
        int completedSendCount
) {
    public boolean isSendCompleted() {
        return totalCount == completedSendCount;
    }
}
