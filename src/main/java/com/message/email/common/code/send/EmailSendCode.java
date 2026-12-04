package com.message.email.common.code.send;

import com.message.email.application.common.mapper.EnumMapper;
import com.message.email.application.common.mapper.EnumMapperType;

public enum EmailSendCode implements EnumMapper {
    DNS_QUERY_RESULT(DnsQueryResultCode.class),
    EMAIL_RESULT(SendResultCode.class),
    SMTP_COMMAND(SmtpCommandType.class)
    ;

    Class<? extends EnumMapperType> code;

    EmailSendCode(Class<? extends EnumMapperType> code) {
        this.code = code;
    }


    @Override
    public String key() {
        return this.name();
    }

    @Override
    public Class<? extends EnumMapperType> code() {
        return this.code;
    }
}
