package com.message.email.adaptor.in.rest.send;

import com.message.email.application.requests.result.SendRequestSaveResult;

public record EmailSendRequestResponse(
        Long requestId,
        String groupKey,
        Integer partitionSize
) {
    public static EmailSendRequestResponse of(SendRequestSaveResult result) {
        return new EmailSendRequestResponse(
                result.sendRequestId(),
                result.groupKey(),
                result.partitionSize()
        );
    }
}
