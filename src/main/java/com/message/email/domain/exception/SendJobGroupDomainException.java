package com.message.email.domain.exception;

import com.message.email.domain.exception.code.DomainErrorCode;
import com.message.email.domain.exception.code.SendJobGroupErrorCode;

public class SendJobGroupDomainException extends DomainException {
    protected SendJobGroupDomainException(DomainErrorCode errorCode, Object[] args) {
        super(errorCode, args);
    }

    public static SendJobGroupDomainException of(SendJobGroupErrorCode errorCode, String... args) {
        return new SendJobGroupDomainException(errorCode, args);
    }
}
