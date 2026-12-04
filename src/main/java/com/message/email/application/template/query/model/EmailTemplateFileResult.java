package com.message.email.application.template.query.model;

import com.message.email.common.code.message.EmailMessageSection;

import java.util.Map;

public record EmailTemplateFileResult(
        Map<EmailMessageSection, EmailTemplateContent> templateContentMap,
        String imageDir
) {
    public static EmailTemplateFileResult of(Map<EmailMessageSection, EmailTemplateContent> templateContentMap, String imageDir) {
        return new EmailTemplateFileResult(templateContentMap, imageDir);
    }
}
