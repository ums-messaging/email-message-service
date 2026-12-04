package com.message.email.adaptor.out.persistence.jpa.repository.projection;

public record SendTargetUploadCountDto(
        long succeedCount,
        long failCount
) {
}
