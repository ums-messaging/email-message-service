package com.message.email.application.template.query.model;

import com.message.email.adaptor.out.storage.AwsS3FileMetadataResponse;
import com.message.email.common.code.message.EmailMessageSection;

public record EmailTemplateContent(
        EmailMessageSection section,
        String contentType,
        String fileKey,
        Long fileSize
) {
    public static EmailTemplateContent of(EmailMessageSection section,
                                          AwsS3FileMetadataResponse response) {
        return new EmailTemplateContent(
                section,
                response.contentType(),
                response.key(),
                response.contentLength()
        );
    }
}
