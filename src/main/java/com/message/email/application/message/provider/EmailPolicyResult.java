package com.message.email.application.message.provider;

import com.message.email.common.code.message.EmailType;
import com.message.email.common.code.message.MessageType;
import com.message.email.domain.message.ConvertMessage;
import com.message.email.domain.message.security.SecurityMail;


public record EmailPolicyResult(
        EmailType emailType,
        MessageType messageType,
        ConvertMessage convertMessage,
        SecurityMail securityMail
        ) {

    public static EmailPolicyResult of(EmailType emailType, MessageType messageType, ConvertMessage convertMessage, SecurityMail securityMail) {
        return new EmailPolicyResult(
                emailType,
                messageType,
                convertMessage,
                securityMail
        );
    }
}
