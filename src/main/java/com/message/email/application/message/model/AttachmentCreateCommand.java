package com.message.email.application.message.model;

import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.common.code.security.SecurityMailCode;

import java.util.Map;

public record AttachmentCreateCommand(
        EnumMapperValue convertType,
        String attachmentName,
        String downloadName,
        String fileKeyTemplate,
        String fileKey,
        Long fileSize,
        Map<SecurityMailCode, EnumMapperValue> securityPolicyMap,
        String passwordHash,
        String passwordFormat
) {

}
