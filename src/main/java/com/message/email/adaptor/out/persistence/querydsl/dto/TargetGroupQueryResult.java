package com.message.email.adaptor.out.persistence.querydsl.dto;

public record TargetGroupQueryResult(
        Long id,
        Long groupId,
        String domain,
        String targetKey,
        String targetName,
        String contact,
        String subject,
        String headerMessage,
        String bodyMessage,
        String footerMessage,
        String attachments
) {
}
