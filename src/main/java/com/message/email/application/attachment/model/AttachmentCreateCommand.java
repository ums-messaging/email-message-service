package com.message.email.application.attachment.model;

import com.message.email.adaptor.in.rest.message.request.AttachmentRequest;
import com.message.email.common.code.message.AttachmentType;

public record AttachmentCreateCommand(
        AttachmentType type,
        String fileKey,
        String attachmentName,
        String downloadName,
        String contentType,
        Long fileSize
) {
    public static AttachmentCreateCommand of(
            AttachmentRequest request,
            AttachmentFindResult result
    ) {

        return new AttachmentCreateCommand(
                AttachmentType.valueOf(result.type().code()),
                result.fileKey(),
                request.attachmentName(),
                request.downloadName(),
                result.contentType(),
                result.fileSize()
        );
    }
}
