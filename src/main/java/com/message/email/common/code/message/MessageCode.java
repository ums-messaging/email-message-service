package com.message.email.common.code.message;

import com.message.email.application.common.mapper.EnumMapper;
import com.message.email.application.common.mapper.EnumMapperType;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum MessageCode implements EnumMapper {
    MESSAGE_TYPE(MessageType.class),
    EMAIL_TYPE(EmailType.class),
    MESSAGE_SECTION(EmailMessageSection.class),
    CONVERT_TYPE(ConvertType.class),
    ATTACHMENT_TYPE(AttachmentType.class)
    ;

    private final Class<? extends EnumMapperType> code;

    @Override
    public String key() {
        return this.name();
    }

    @Override
    public Class<? extends EnumMapperType> code() {
        return this.code;
    }
}
