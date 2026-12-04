package com.message.email.application.common.mapper;

import com.message.email.common.code.file.FileCode;
import com.message.email.common.code.message.MessageCode;
import com.message.email.common.code.send.EmailSendCode;
import com.message.email.common.code.security.SecurityMailCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class EnumMapperRegistry {
    private final EnumMapperFactory factory;

    public EnumMapperRegistry(EnumMapperFactory factory) {
        this.factory = factory;
        factory.register(EmailSendCode.class);
        factory.register(MessageCode.class);
        factory.register(FileCode.class);
        factory.register(SecurityMailCode.class);
    }
}
