package com.message.email.adaptor.in.config.mapper;

import com.message.email.adaptor.in.config.properties.MessageProperties;
import com.message.email.application.common.mapper.EnumMapperFactory;
import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.application.message.config.SecurityMailConfig;

import com.message.email.common.code.security.EncryptionTypeEnum;
import com.message.email.common.code.security.PasswordHashEnum;
import com.message.email.common.code.security.PermissionMaskEnum;
import com.message.email.common.code.security.SecurityMailCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class MessageConfigMapper {
    private final EnumMapperFactory factory;
    public SecurityMailConfig toSecurityConfig(MessageProperties properties) {
        MessageProperties.SecurityProperties securityProperties = properties.getSecurityProperties();

        EnumMapperValue encryptionType = findSecurityCode(securityProperties, SecurityMailCode.ENCRYPTION_TYPE, EnumMapperValue.fromEnumMapperType(EncryptionTypeEnum.ASE256));
        EnumMapperValue passwordHash = findSecurityCode(securityProperties, SecurityMailCode.PASSWORD_HASH, EnumMapperValue.fromEnumMapperType(PasswordHashEnum.SHA256));
        EnumMapperValue permissionMask = findSecurityCode(securityProperties, SecurityMailCode.PERMISSION_MASK, EnumMapperValue.fromEnumMapperType(PermissionMaskEnum.NONE));

        return SecurityMailConfig.of(
                encryptionType, passwordHash, permissionMask
        );
    }

    private EnumMapperValue findSecurityCode(MessageProperties.SecurityProperties securityProperties, SecurityMailCode permissionMask, EnumMapperValue NONE) {
        return Optional.ofNullable(securityProperties.getEncryptionType())
                .map(v -> factory.findEnumMapperValue(permissionMask, v))
                .orElse(NONE);
    }
}
