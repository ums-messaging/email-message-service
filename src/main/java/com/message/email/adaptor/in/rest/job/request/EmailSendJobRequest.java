package com.message.email.adaptor.in.rest.job.request;


public record EmailSendJobRequest(
        Long requestId,
        String messageId,
        String senderKey,
        String customerId,
        String customerKey,
        String downloadUrl,
        String expiredAt
) {

}
