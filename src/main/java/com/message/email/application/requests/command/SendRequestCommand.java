package com.message.email.application.requests.command;

import com.message.email.adaptor.in.rest.send.request.EmailSendRequestRequest;
import com.message.email.domain.job.Sender;

public record SendRequestCommand(
        Long requestId,
        Long messageId,
        String customerId,
        String customerKey,
        Sender sender
) {
    public static SendRequestCommand of(EmailSendRequestRequest request, Sender sender) {
        return new SendRequestCommand(
                request.requestId(),
                Long.parseLong(request.messageId()),
                request.customerId(),
                request.customerKey(),
                sender
        );
    }
}
