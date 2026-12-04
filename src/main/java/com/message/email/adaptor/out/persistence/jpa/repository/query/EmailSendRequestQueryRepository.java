package com.message.email.adaptor.out.persistence.jpa.repository.query;

import com.message.email.adaptor.out.persistence.jpa.repository.projection.SendRequestReportQueryDto;
import com.message.email.adaptor.out.persistence.jpa.repository.projection.SendTargetUploadCountDto;

import java.util.Optional;

public interface EmailSendRequestQueryRepository {
    Optional<SendRequestReportQueryDto> countSendRequestReport(Long requestId);
}
