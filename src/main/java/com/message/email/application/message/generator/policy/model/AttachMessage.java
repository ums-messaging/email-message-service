package com.message.email.application.message.generator.policy.model;


import com.message.email.common.code.message.AttachmentType;
import com.message.email.common.code.message.ConvertType;
import com.message.email.common.code.security.EncryptionTypeEnum;
import com.message.email.common.code.security.PasswordHashEnum;
import com.message.email.common.code.security.PasswordType;
import com.message.email.common.code.security.PermissionMaskEnum;
import com.message.email.domain.attachment.EmailAttachment;
import com.message.email.domain.common.FileMetadata;
import com.message.email.domain.common.MultiPartFile;
import com.message.email.domain.message.ConvertMessage;
import com.message.email.domain.message.security.SecurityMail;

public record AttachMessage(
        Long id,
        AttachmentType attachmentType,
        ConvertType convertType,
        String contentType,
        String fileKey,
        String fileKeyTemplate,
        String attachmentName,
        String downloadName,
        EncryptionTypeEnum encryptionType,
        PasswordHashEnum passwordHash,
        PasswordType passwordType,
        PermissionMaskEnum permissionMask
) {
    public static AttachMessage of(EmailAttachment attachment) {
        FileMetadata metadata = attachment.getMetadata();
        MultiPartFile multipart = attachment.getMultipart();
        return new AttachMessage(
                attachment.getId(),
                attachment.getType(),
                ConvertType.NONE,
                metadata.contentType(),
                metadata.fileKey(),
                multipart.fileKeyTemplate(),
                multipart.attachmentName(),
                multipart.downloadName(),
                EncryptionTypeEnum.NONE,
                null,
                null,
                null
        );
    }

    public static AttachMessage of( Long messageId,
                                    SecurityMail securityMail,
                                    ConvertMessage convertMessage,
                                    FileMetadata metadata) {
        MultiPartFile file = convertMessage.metadata();
        return new AttachMessage(
                messageId,
                AttachmentType.DIRECT,
                convertMessage.convertType(),
                metadata.contentType(),
                metadata.fileKey(),
                file.fileKeyTemplate(),
                file.attachmentName(),
                file.downloadName(),
                securityMail.encryptionType(),
                securityMail.passwdHash(),
                securityMail.passwdType(),
                securityMail.permissionMask()
        );
    }
}
