package com.message.email.application.message.query.result;

import com.message.email.domain.template.EmailTemplate;

public record SendMessageQueryResult(
        Long messageId,
        String subject,
        String header,
        String body,
        String footer,
        String cover,
        String imageDir
) {
    public static SendMessageQueryResult of(Long messageId, String subject, EmailTemplate template) {
        return new SendMessageQueryResult(
                messageId,
                subject,
                template.getHeader().fileKey(),
                template.getBody().fileKey(),
                template.getFooter().fileKey(),
                template.getCover().fileKey(),
                template.getImageDir()
        );
    }
}
