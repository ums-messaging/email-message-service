package com.message.email.adaptor.in.rest.send.request;

public record SendRequestCommand(
        Long requestId,
        String customerId,
        String customerKey
) {
}
