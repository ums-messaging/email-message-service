package com.message.email.application.message.generator.policy;

import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.application.message.generator.policy.model.AttachMessage;
import com.message.email.application.message.generator.resolver.ConvertMessageCommand;
import com.message.email.common.code.message.ConvertType;
import com.message.email.domain.message.ConvertMessage;
import com.message.email.domain.template.EmailTemplate;
import com.message.email.application.message.generator.policy.model.EmailConvertPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AttachmentEmailConvertPolicy implements EmailMessageConvertPolicy {

    @Override
    public boolean supports(EnumMapperValue convertType) {
        return ConvertType.NONE != ConvertType.valueOf(convertType.code());
    }

    @Override
    public EmailConvertPolicy convert(ConvertMessageCommand command) {
        EmailTemplate template = command.template();
        ConvertType convertType = ConvertType.valueOf(command.convertType().code());
        ConvertMessage convertMessage = command.convertMessage();
        AttachMessage attachMessage =
                AttachMessage.of(command.messageId(), command.securityMail(), convertMessage, template.getBody());
        return EmailConvertPolicy.of(template.getCover(), attachMessage);
    }
}