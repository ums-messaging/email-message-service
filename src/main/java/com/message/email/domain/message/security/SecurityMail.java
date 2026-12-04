package com.message.email.domain.message.security;

import com.message.email.adaptor.out.persistence.jpa.entity.EmailSendMessageEntity;
import com.message.email.common.code.message.EmailType;
import com.message.email.common.code.security.EncryptionTypeEnum;
import com.message.email.common.code.security.PasswordHashEnum;
import com.message.email.common.code.security.PasswordType;
import com.message.email.common.code.security.PermissionMaskEnum;

public record SecurityMail (
        EncryptionTypeEnum encryptionType,
        PasswordHashEnum passwdHash,
        PermissionMaskEnum permissionMask,
        PasswordType passwdType
) {

    public static SecurityMail of(EncryptionTypeEnum encryptionType,
                                  PasswordHashEnum passwdHash,
                                  PermissionMaskEnum permissionMask,
                                  PasswordType passwdType) {
        return new SecurityMail(
                encryptionType,
                passwdHash,
                permissionMask,
                passwdType
        );
    }


    public static SecurityMail fromEntity(EmailType type, EmailSendMessageEntity entity) {
        if(EmailType.SECURITY == type) {
            return new SecurityMail(
                EncryptionTypeEnum.valueOf(entity.getEncryptionType()),
                    PasswordHashEnum.valueOf(entity.getPasswdHash()),
                    PermissionMaskEnum.valueOf(entity.getPermissionMask()),
                PasswordType.valueOf(entity.getPasswdType())
            );
        }
        return null;
    }

}
