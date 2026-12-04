package com.message.email.application.send.job.model;

import com.message.email.application.message.generator.policy.model.EmailConvertPolicy;
import com.message.email.domain.common.FileMetadata;
import com.message.email.domain.template.EmailTemplate;

public record MailBodyMessage(
   String header,
   String body,
   String footer
) {
    public static MailBodyMessage of(EmailTemplate template, EmailConvertPolicy convertMessage) {
        FileMetadata header = template.getHeader();
        FileMetadata body = convertMessage.body();
        FileMetadata footer = template.getFooter();

        return new MailBodyMessage(
                header.fileKey(),
                body.fileKey(),
                footer.fileKey()
        );
    }
}
