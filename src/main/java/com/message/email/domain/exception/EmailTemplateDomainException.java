package com.message.email.domain.exception;

import com.message.email.domain.exception.code.DomainErrorCode;

public class EmailTemplateDomainException extends DomainException  {
    protected EmailTemplateDomainException(DomainErrorCode errorCode, Object[] args) {
        super(errorCode, args);
    }
}
