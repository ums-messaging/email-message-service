package com.message.email.application.message.config;


import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.common.code.security.EncryptionTypeEnum;
import com.message.email.common.code.security.PasswordHashEnum;
import com.message.email.common.code.security.PermissionMaskEnum;


public record SecurityMailConfig(
   EncryptionTypeEnum encryptionType,
   PasswordHashEnum passwordHash,
   PermissionMaskEnum permissionMask
) {
    public static SecurityMailConfig of(EnumMapperValue encryptionType,
                                        EnumMapperValue passwordHash,
                                        EnumMapperValue permissionMask
                                        ) {
        return new SecurityMailConfig(
                EncryptionTypeEnum.valueOf(encryptionType.code()),
                PasswordHashEnum.valueOf(passwordHash.code()),
                PermissionMaskEnum.valueOf(permissionMask.code())
        );
    }
}
