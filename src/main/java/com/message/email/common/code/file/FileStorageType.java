package com.message.email.common.code.file;

import com.message.email.application.common.mapper.EnumMapperType;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum FileStorageType implements EnumMapperType {
    LOCAL("local", "local"), S3("S3", "AWS S3 Service");

    private final String code;
    private final String description;

    @Override
    public String code() {
        return this.name();
    }

    @Override
    public String value() {
        return this.code;
    }

    @Override
    public String description() {
        return this.description;
    }
}
