package com.message.email.application.message.security;

import com.message.email.application.common.mapper.EnumMapperFactory;
import com.message.email.adaptor.in.config.MessageConfigProvider;
import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.application.message.config.SecurityMailConfig;
import com.message.email.application.message.security.model.SecurityMailCommand;
import com.message.email.common.code.security.*;
import com.message.email.domain.message.security.SecurityMail;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Map;


@Component
@RequiredArgsConstructor
public class SecurityMailAssembler {
    private final EnumMapperFactory mapperFactory;
    private final MessageConfigProvider provider;

    public SecurityMail assemble(SecurityMailCommand command) {
        SecurityMailConfig config = provider.loadSecurityMail();
        Map<SecurityMailCode, String> policyMap = command.policyMap();

        EncryptionTypeEnum encryptionType = findEncryptionType(config, policyMap.get(SecurityMailCode.ENCRYPTION_TYPE));
        PasswordHashEnum passwordHash = findPasswordHash(config, policyMap.get(SecurityMailCode.PASSWORD_HASH));
        PermissionMaskEnum permissionMask = findPermissionMask(config, policyMap.get(SecurityMailCode.PERMISSION_MASK));

        return SecurityMail.of(encryptionType, passwordHash, permissionMask, PasswordType.PASSWORD_POLICY);
    }

    private EncryptionTypeEnum findEncryptionType(SecurityMailConfig config, String codeValue) {
        if(StringUtils.hasText(codeValue)) {
            EnumMapperValue enumValue = mapperFactory.findEnumMapperValue(SecurityMailCode.ENCRYPTION_TYPE, codeValue);
            return EncryptionTypeEnum.valueOf(enumValue.code());
        }
        return config.encryptionType();
    }
    public PasswordHashEnum findPasswordHash(SecurityMailConfig config, String codeValue) {
        if(StringUtils.hasText(codeValue)) {
            EnumMapperValue enumValue = mapperFactory.findEnumMapperValue(SecurityMailCode.PASSWORD_HASH, codeValue);
            return PasswordHashEnum.valueOf(enumValue.code());
        }
        return config.passwordHash();
    }
    public PermissionMaskEnum findPermissionMask(SecurityMailConfig config, String codeValue) {
        if(StringUtils.hasText(codeValue)) {
            EnumMapperValue enumValue = mapperFactory.findEnumMapperValue(SecurityMailCode.PERMISSION_MASK, codeValue);
            return PermissionMaskEnum.valueOf(enumValue.code());
        }
        return config.permissionMask();
    }
}