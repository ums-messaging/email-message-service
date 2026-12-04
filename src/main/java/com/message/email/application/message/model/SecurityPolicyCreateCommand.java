package com.message.email.application.message.model;

import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.common.code.security.SecurityMailCode;

public record SecurityPolicyCreateCommand(
        SecurityMailCode codeKey,
        EnumMapperValue codeValue
) {
    public static SecurityPolicyCreateCommand of(SecurityMailCode codeKey, EnumMapperValue codeValue) {
        if(codeValue == null) {
            return new SecurityPolicyCreateCommand(codeKey, null);
        }
        return new SecurityPolicyCreateCommand(codeKey, codeValue);
    }
}
