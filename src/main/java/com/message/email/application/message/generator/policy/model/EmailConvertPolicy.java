package com.message.email.application.message.generator.policy.model;

import com.message.email.domain.common.FileMetadata;

public record EmailConvertPolicy(
        FileMetadata body,
        AttachMessage attachMessage
) {
    public static EmailConvertPolicy of(FileMetadata body, AttachMessage attachMessage) {
        return new EmailConvertPolicy(
                body, attachMessage
        );
    }

    public static EmailConvertPolicy of(FileMetadata body) {
        return new EmailConvertPolicy(body,null);
    }
}
