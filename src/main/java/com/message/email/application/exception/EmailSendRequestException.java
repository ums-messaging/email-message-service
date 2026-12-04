package com.message.email.application.exception;

import com.message.email.application.exception.code.EmailSendRequestErrorCode;

public class EmailSendRequestException extends BusinessException {
    protected EmailSendRequestException(EmailSendRequestErrorCode errorCode, Object[] args) {
        super(errorCode, args);
    }

    public static EmailSendRequestException of(EmailSendRequestErrorCode errorCode, Object... args) {
        return new EmailSendRequestException(errorCode, args);
    }
}
