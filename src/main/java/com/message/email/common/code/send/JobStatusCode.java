package com.message.email.common.code.send;

import com.message.email.application.common.mapper.EnumMapperType;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum JobStatusCode implements EnumMapperType {
    ;

    private final String value;
    private final String description;

    @Override
    public String code() {
        return this.name();
    }

    @Override
    public String value() {
        return this.value;
    }

    @Override
    public String description() {
        return this.description;
    }
}
