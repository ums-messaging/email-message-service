package com.message.email.domain.exception;

import com.message.email.domain.exception.code.DomainErrorCode;

public class SendTargetRequestDomainException extends DomainException  {
    protected SendTargetRequestDomainException(DomainErrorCode errorCode, Object[] args) {
        super(errorCode, args);
    }
}
