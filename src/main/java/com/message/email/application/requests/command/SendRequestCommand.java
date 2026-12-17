package com.message.email.application.requests.command;

import com.message.email.adaptor.in.queue.kafka.payload.SendJobPayload;
import com.message.email.adaptor.in.rest.job.request.EmailSendJobRequest;
import com.message.email.domain.job.Sender;

public record SendRequestCommand(
        Long requestId,
        Long messageId,
        String customerId,
        String customerKey,
        Sender sender
) {
    public static SendRequestCommand of(SendJobPayload payload, Sender sender) {
        return new SendRequestCommand(
                payload.requestId(),
                Long.parseLong(payload.messageId()),
                payload.customerId(),
                payload.customerKey(),
                sender
        );
    }

    public static SendRequestCommand of(EmailSendJobRequest request, Sender sender) {
        return new SendRequestCommand(
                request.requestId(),
                Long.parseLong(request.messageId()),
                request.customerId(),
                request.customerKey(),
                sender
        );
    }
}
