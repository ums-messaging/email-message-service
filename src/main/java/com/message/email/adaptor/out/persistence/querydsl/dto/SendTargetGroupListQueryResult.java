package com.message.email.adaptor.out.persistence.querydsl.dto;

import com.message.email.domain.target.SendTargetPayload;

import java.util.List;

public record SendTargetGroupListQueryResult(
    String groupKey,
    List<SendTargetPayload> targetList
) {
}
