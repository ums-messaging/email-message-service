package com.message.email.application.message.generator.policy;

import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.application.message.generator.policy.model.EmailConvertPolicy;
import com.message.email.application.message.generator.resolver.ConvertMessageCommand;
import com.message.email.common.code.message.ConvertType;
import com.message.email.domain.template.EmailTemplate;
import org.springframework.stereotype.Component;


@Component
public class IdentityEmailConvertPolicy implements EmailMessageConvertPolicy {
    @Override
    public boolean supports(EnumMapperValue mapperValue) {
        return ConvertType.NONE == ConvertType.valueOf(mapperValue.code());
    }


    @Override
    public EmailConvertPolicy convert(ConvertMessageCommand command) {
        EmailTemplate template = command.template();
        return EmailConvertPolicy.of(template.getBody());
    }
}
