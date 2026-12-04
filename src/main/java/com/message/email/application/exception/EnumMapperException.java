package com.message.email.application.exception;


import com.message.email.application.common.mapper.EnumMapper;
import com.message.email.application.exception.code.EnumMapperErrorCode;

public class EnumMapperException extends BusinessException {
    protected EnumMapperException(EnumMapperErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }


    public static EnumMapperException of(EnumMapper key, String value) {
        return new EnumMapperException(EnumMapperErrorCode.INVALID_CODE, key.code(), value);
    }

    public static EnumMapperException of(EnumMapper key) {
        return new EnumMapperException(EnumMapperErrorCode.INVALID_CODE, key.code());
    }
}
