package com.message.email.application.message.command;

import com.message.email.adaptor.in.rest.message.request.MessageCreateRequest;
import com.message.email.application.message.provider.EmailPolicyResult;
import com.message.email.common.code.message.EmailType;
import com.message.email.common.code.message.MessageType;
import com.message.email.domain.message.ConvertMessage;
import com.message.email.domain.message.security.SecurityMail;


public record EmailSendMessageCreateCommand(
        EmailType type,
        MessageType messageType,
        SecurityMail securityMail,
        ConvertMessage convertMessage,
        String customerId,
        Long templateId,
        String subject,
        String title,
        String description
) {
    public static EmailSendMessageCreateCommand of(String customerId, MessageCreateRequest request, EmailPolicyResult result) {
        return new EmailSendMessageCreateCommand(
                result.emailType(),
                result.messageType(),
                result.securityMail(),
                result.convertMessage(),
                customerId,
                request.templateId(),
                request.subject(),
                request.title(),
                request.description()
        );
    }
}
