package com.message.email.adaptor.in.rest.send.request;


public record EmailSendRequestRequest(
        Long requestId,
        String messageId,
        String senderKey,
        String customerId,
        String customerKey,
        String downloadUrl,
        String expiredAt
) {

}
