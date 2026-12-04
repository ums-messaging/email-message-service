package com.message.email.adaptor.in.rest.exception.model;


import com.message.email.application.common.mapper.EnumMapperValue;

public record ErrorResponse(
        String field,
        String reason
) {
    public static ErrorResponse of(String field, EnumMapperValue messageCode) {
        return new ErrorResponse(field, messageCode.description());
    }


}
