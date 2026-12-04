package com.message.email.application.exception;

import com.message.email.application.exception.code.SecurityMailErrorCode;

public class SecurityMailException extends BusinessException {
    protected SecurityMailException(SecurityMailErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }

    public static SecurityMailException of(SecurityMailErrorCode errorCode, Object... args) {
        return new SecurityMailException(errorCode, args);
    }
}
