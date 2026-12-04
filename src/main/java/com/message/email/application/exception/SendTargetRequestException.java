package com.message.email.application.exception;

import com.message.email.application.exception.code.BusinessErrorCode;
import com.message.email.application.exception.code.SendTargetRequestErrorCode;

public class SendTargetRequestException extends BusinessException {
    protected SendTargetRequestException(BusinessErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }

    public static SendTargetRequestException of(SendTargetRequestErrorCode errorCode, Object... args) {
        return new SendTargetRequestException(errorCode, args);
    }
}
