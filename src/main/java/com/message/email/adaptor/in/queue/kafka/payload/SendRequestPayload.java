package com.message.email.adaptor.in.queue.kafka.payload;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.message.email.domain.target.SendTargetPayload;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SendRequestPayload (
        @JsonAlias("id")
        Long sendRequestId,
        String customerId,
        String customerKey,
        Long groupId,
        String groupKey,
        List<SendTargetPayload> targetList
) {
}
