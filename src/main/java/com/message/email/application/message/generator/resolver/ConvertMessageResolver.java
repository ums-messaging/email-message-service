package com.message.email.application.message.generator.resolver;

import com.message.email.application.exception.EmailSendMessageException;
import com.message.email.application.exception.code.EmailSendMessageErrorCode;
import com.message.email.application.message.generator.policy.model.EmailConvertPolicy;
import com.message.email.application.message.generator.policy.EmailMessageConvertPolicy;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ConvertMessageResolver {
    private final List<EmailMessageConvertPolicy> policies;

    public EmailConvertPolicy resolve(ConvertMessageCommand command) {
        EmailConvertPolicy convertPolicy = policies
                .stream()
                .filter(p -> p.supports(command.convertType()))
                .findFirst()
                .map(p -> p.convert(command))
                .orElseThrow(() -> EmailSendMessageException.of(EmailSendMessageErrorCode.CONVERT_ERROR, command.convertType().code()));
        return convertPolicy;
    }
}
