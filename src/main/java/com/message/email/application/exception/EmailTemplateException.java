package com.message.email.application.exception;

import com.message.email.application.exception.code.TemplateErrorCode;

public class EmailTemplateException extends BusinessException {
    protected EmailTemplateException(TemplateErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }

    public static EmailTemplateException of(TemplateErrorCode errorCode, Object... args) {
        return new EmailTemplateException(errorCode, args);
    }
}
