package com.message.email.domain.exception;

import com.message.email.domain.exception.code.DomainErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.text.MessageFormat;

@Getter
@RequiredArgsConstructor
public abstract class DomainException extends RuntimeException {
    private final DomainErrorCode errorCode;
    private final Object[] args;

    public String getErrorMessage() {
        return MessageFormat.format(errorCode.getErrorMessage(), args);
    }
}
