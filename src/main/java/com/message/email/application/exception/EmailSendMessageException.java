package com.message.email.application.exception;

import com.message.email.application.exception.code.EmailSendMessageErrorCode;

public class EmailSendMessageException extends BusinessException {
    protected EmailSendMessageException(EmailSendMessageErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }

    public static EmailSendMessageException of(EmailSendMessageErrorCode errorCode, Object... args) {
        return new EmailSendMessageException(errorCode, args);
    }

}
