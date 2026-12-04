package com.message.email.common.code.message;


import com.message.email.application.common.mapper.EnumMapperType;

public enum MessageType implements EnumMapperType {
    ADVERTISE("AD", "(광고)"),
    NONE("NONE", "");

    String value;
    String description;

    MessageType(String value, String description) {
        this.value = value;
        this.description = description;
    }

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
