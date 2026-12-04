package com.message.email.application.requests.result;

import com.message.email.domain.attachment.EmailAttachment;
import com.message.email.domain.message.EmailSendMessage;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.template.EmailTemplate;

import java.util.List;

public record SendRequestQueryResult (
        EmailSendJob sendJob,
        EmailSendMessage message,
        EmailTemplate template,
        List<EmailAttachment> attachmentList
) {
    public static SendRequestQueryResult of(EmailSendJob sendJob, EmailSendMessage message, EmailTemplate template, List<EmailAttachment> attachments) {
        return new SendRequestQueryResult(sendJob, message, template, attachments);
    }
}
