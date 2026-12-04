package com.message.email.common.code.file;

import com.message.email.application.common.mapper.EnumMapper;
import com.message.email.application.common.mapper.EnumMapperType;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum FileCode implements EnumMapper {
    FILE_CONTENT_TYPE(FileContentType.class),
    FILE_STORAGE_TYPE(FileStorageType.class)
    ;

    private final Class<? extends EnumMapperType> clz;

    @Override
    public String key() {
        return this.name();
    }

    @Override
    public Class<? extends EnumMapperType> code() {
        return this.clz;
    }
}
