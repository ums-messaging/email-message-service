package com.message.email.application.requests.result;


import com.message.email.application.send.job.config.SendJobConfig;
import com.message.email.domain.job.EmailSendJob;

public record SendRequestSaveResult(
        Long sendRequestId,
        Long requestId,
        String from,
        String fromName,
        String groupKey,
        int partitionSize

) {
    public static SendRequestSaveResult of(EmailSendJob job, SendJobConfig config) {
        return new SendRequestSaveResult(
                job.sendRequestId(),
                job.id(),
                job.sender().from(),
                job.sender().fromName(),
                config.groupKey(),
                config.partitionSize()
        );
    }
}
