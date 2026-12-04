package com.message.email.adaptor.out.persistence.jpa.repository.query;

import com.message.email.adaptor.out.persistence.querydsl.dto.SendTargetResultGroupDto;

import java.util.List;

public interface SendTargetResultQueryRepository {
    List<SendTargetResultGroupDto> findBySendRequestIdGroupByResultCode(Long sendRequestId);
}
