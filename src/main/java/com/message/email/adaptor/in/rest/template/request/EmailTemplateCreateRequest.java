package com.message.email.adaptor.in.rest.template.request;

public record EmailTemplateCreateRequest(
        String templateKey,
        String imageDir
) {
}
