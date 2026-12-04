package com.message.email.application.message.security.model;

import com.message.email.adaptor.in.rest.message.request.SecurityMailRequest;
import com.message.email.common.code.security.PasswordType;
import com.message.email.common.code.security.SecurityMailCode;

import java.util.Map;


public record SecurityMailCommand(
        Map<SecurityMailCode, String> policyMap,
        Map<PasswordType, String> passwordTypeMap
) {
    public static SecurityMailCommand of(SecurityMailRequest request) {
        Map<SecurityMailCode, String> securityPolicyMap = request.toMap();
        Map<PasswordType, String> passwordTypeMap = request.toPasswordTypeMap();

        return new SecurityMailCommand(
                securityPolicyMap,
                passwordTypeMap
        );
    }

}
