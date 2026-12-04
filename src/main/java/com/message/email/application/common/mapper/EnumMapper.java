package com.message.email.application.common.mapper;

public interface EnumMapper {
    String key();
    Class<? extends EnumMapperType> code();
}
