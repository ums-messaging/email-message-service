package com.message.email.application.send.job.result;

import com.message.email.adaptor.out.persistence.querydsl.dto.DomainGroupCountDto;

public record DomainGroupResult(
   Long sendRequestId,
   String groupKey,
   int partitionCount
) {
    public static DomainGroupResult of(Long sendRequestId, DomainGroupCountDto dto, int partitionSize) {
        return new DomainGroupResult(
                sendRequestId,
                dto.domainKey(),
                (int) (dto.totalCount() + partitionSize - 1) / partitionSize
        );
    }
}
