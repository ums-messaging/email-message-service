package com.message.email.application.message.command;

import com.message.email.common.code.message.ConvertType;
import com.message.email.common.code.message.EmailType;
import com.message.email.domain.attachment.EmailAttachment;
import com.message.email.domain.message.EmailSendMessage;

import java.util.List;
import java.util.Optional;

public record SendMessageCreateSummary(
        String messageId,
        ConvertType convertType,
        EmailType emailType,
        Integer attachmentCount
) {
    public static SendMessageCreateSummary of(EmailSendMessage sendMessage, List<EmailAttachment> attachments) {
        return new SendMessageCreateSummary(
                sendMessage.getId().toString(),
                Optional.ofNullable(sendMessage.getConvertMessage())
                        .map(v -> v.convertType())
                        .orElseGet(() -> ConvertType.NONE),
                sendMessage.getType(),
                attachments.size()
        );
    }
}
