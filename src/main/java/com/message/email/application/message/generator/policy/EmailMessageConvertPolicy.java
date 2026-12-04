package com.message.email.application.message.generator.policy;

import com.message.email.application.common.mapper.EnumMapperSelector;
import com.message.email.application.message.generator.policy.model.EmailConvertPolicy;
import com.message.email.application.message.generator.resolver.ConvertMessageCommand;

public interface EmailMessageConvertPolicy extends EnumMapperSelector {
    EmailConvertPolicy convert(ConvertMessageCommand command);
}
