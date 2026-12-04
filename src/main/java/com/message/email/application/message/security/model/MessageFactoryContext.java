package com.message.email.application.message.security.model;

import com.message.email.application.requests.result.SendRequestQueryResult;
import com.message.email.domain.attachment.EmailAttachment;
import com.message.email.domain.message.EmailSendMessage;
import com.message.email.domain.template.EmailTemplate;

import java.util.List;


public record MessageFactoryContext(
        EmailSendMessage message,
        EmailTemplate template,
        List<EmailAttachment> attachments
) {
    public static MessageFactoryContext of(SendRequestQueryResult result) {
        return new MessageFactoryContext(
            result.message(),
            result.template(),
            result.attachmentList()
        );
    }
}
