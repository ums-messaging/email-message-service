package com.message.email.application.attachment.model;

import com.message.email.adaptor.out.storage.AwsS3FileMetadataResponse;
import com.message.email.application.common.mapper.EnumMapperValue;

public record AttachmentFindResult(
        EnumMapperValue type,
        String fileKey,
        String contentType,
        Long fileSize
) {
    public static AttachmentFindResult of(EnumMapperValue type, AwsS3FileMetadataResponse response) {
        return new AttachmentFindResult(type, response.key(), response.contentType(), response.contentLength());
    }

    public static AttachmentFindResult of(EnumMapperValue type, String fileKey) {
        return new AttachmentFindResult(type, fileKey, null, null);
    }
}
