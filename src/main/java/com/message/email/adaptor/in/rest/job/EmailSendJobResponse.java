package com.message.email.adaptor.in.rest.job;

import com.message.email.application.requests.result.SendRequestSaveResult;

public record EmailSendJobResponse(
        Long requestId,
        String groupKey,
        Integer partitionSize
) {
    public static EmailSendJobResponse of(SendRequestSaveResult result) {
        return new EmailSendJobResponse(
                result.sendRequestId(),
                result.groupKey(),
                result.partitionSize()
        );
    }
}
