package com.message.email.common.code.message;


import com.message.email.application.common.mapper.EnumMapperType;

public enum ConvertType implements EnumMapperType {
    PDF("PDF", "pdf"),
    HTML("HTML", "html"),
    NONE("NONE", "");

    String value;
    String description;

    ConvertType(String value, String description) {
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
