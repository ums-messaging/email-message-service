package com.message.email.application.message.generator.resolver;

import com.github.f4b6a3.uuid.UuidCreator;
import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.domain.message.ConvertMessage;
import com.message.email.domain.message.EmailSendMessage;
import com.message.email.domain.message.security.SecurityMail;
import com.message.email.domain.template.EmailTemplate;

public record ConvertMessageCommand(
    Long messageId,
    EnumMapperValue convertType,
    ConvertMessage convertMessage,
    SecurityMail securityMail,
    EmailTemplate template
) {
    public static ConvertMessageCommand of(EnumMapperValue convertType, EmailSendMessage message, EmailTemplate template) {
        return new ConvertMessageCommand(
                message.getId(),
                convertType,
                message.getConvertMessage(),
                message.getSecurityMail(),
                template
        );
    }
}
