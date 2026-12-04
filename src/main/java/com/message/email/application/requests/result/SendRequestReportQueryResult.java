package com.message.email.application.requests.result;

import com.message.email.domain.job.EmailSendJob;

public record SendRequestReportQueryResult(
        EmailSendJob sendRequest,
        Long failCount
) {
}
