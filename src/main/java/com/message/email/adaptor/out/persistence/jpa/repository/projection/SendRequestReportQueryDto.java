package com.message.email.adaptor.out.persistence.jpa.repository.projection;

import com.message.email.adaptor.out.persistence.jpa.entity.EmailSendJobEntity;

public record SendRequestReportQueryDto(
        EmailSendJobEntity sendRequest,
        Long failCount
) {
}
