package com.message.email.adaptor.in.rest.job.request;

public record SendRequestCommand(
        Long requestId,
        String customerId,
        String customerKey
) {
}
