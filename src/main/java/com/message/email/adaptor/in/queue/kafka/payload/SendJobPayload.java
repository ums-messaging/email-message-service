package com.message.email.adaptor.in.queue.kafka.payload;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SendJobPayload(
        Long requestId,
        String messageId,
        String senderKey,
        String customerId,
        String customerKey
) {
}
