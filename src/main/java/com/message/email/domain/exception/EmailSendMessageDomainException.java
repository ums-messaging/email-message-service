package com.message.email.domain.exception;

import com.message.email.domain.exception.code.DomainErrorCode;

public class EmailSendMessageDomainException extends DomainException {
    protected EmailSendMessageDomainException(DomainErrorCode errorCode, Object[] args) {
        super(errorCode, args);
    }
}
