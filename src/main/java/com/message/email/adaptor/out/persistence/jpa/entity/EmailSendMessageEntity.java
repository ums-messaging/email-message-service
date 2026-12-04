package com.message.email.adaptor.out.persistence.jpa.entity;


import com.message.email.common.code.message.ConvertType;
import com.message.email.common.code.message.EmailType;
import com.message.email.common.code.security.EncryptionTypeEnum;
import com.message.email.common.code.security.PasswordHashEnum;
import com.message.email.common.code.security.PasswordType;
import com.message.email.common.code.security.PermissionMaskEnum;
import com.message.email.domain.common.MultiPartFile;
import com.message.email.domain.message.ConvertMessage;
import com.message.email.domain.message.EmailSendMessage;
import com.message.email.domain.message.security.SecurityMail;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Table(name = "email_send_message")
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class EmailSendMessageEntity extends BaseEntity {
    @Id
    @GeneratedValue
    private Long id;
    private String type;

    private String title;
    private String description;

    private String encryptionType;
    private String passwdType;
    private String passwdHash;
    private String permissionMask;

    private String subject;

    private String convertType;
    private String fileKeyTemplate;
    private String attachmentName;
    private String downloadName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id")
    private EmailTemplateEntity template;

    @OneToMany(mappedBy = "message", fetch = FetchType.LAZY)
    private List<EmailAttachmentEntity> attachmentList = new ArrayList<>();

    public static EmailSendMessageEntity fromDomain(EmailSendMessage message) {
        EmailSendMessageEntity entity = new EmailSendMessageEntity(message);
        entity.assignSecurityMail(message.getSecurityMail());
        entity.convertMessage(message.getConvertMessage());
        return entity;
    }
    protected EmailSendMessageEntity(EmailSendMessage domain) {
        this.id = domain.getId();
        this.type = domain.getType().code();
        this.title = domain.getTitle();
        this.description = domain.getDescription();
        this.subject = domain.getSubject();
    }

    public void assignTemplate(EmailTemplateEntity template) {
        this.template = template;
    }

    private void convertMessage(ConvertMessage convertMessage) {
        if(convertMessage!=null) {
            MultiPartFile metadata = convertMessage.metadata();
            this.convertType = convertMessage.convertType().code();
            if(metadata != null) {
                this.attachmentName = metadata.attachmentName();
                this.description = metadata.downloadName();
                this.fileKeyTemplate = metadata.fileKeyTemplate();
            }
        }
    }

    private void assignSecurityMail(SecurityMail securityMail) {
        if(securityMail != null) {
            this.encryptionType = securityMail.encryptionType().code();
            this.permissionMask = securityMail.permissionMask().code();
            this.passwdHash = securityMail.passwdHash().code();
            this.passwdType = securityMail.passwdType().code();
        }
    }

    public EmailSendMessage toDomain() {
        return EmailSendMessage.fromEntity(this);
    }

    public ConvertMessage convertMessage() {
        if(!convertType.equals(ConvertType.NONE.code())) {
            MultiPartFile file = new MultiPartFile(this.fileKeyTemplate, this.attachmentName, this.downloadName);
            return new ConvertMessage(ConvertType.valueOf(convertType), file);
        }
        return new ConvertMessage(ConvertType.NONE, null);
    }

    public SecurityMail securityMail() {
        if(type.equals(EmailType.SECURITY.code())) {
            return new SecurityMail(
                    EncryptionTypeEnum.valueOf(encryptionType),
                    PasswordHashEnum.valueOf(passwdHash),
                    PermissionMaskEnum.valueOf(permissionMask),
                    PasswordType.valueOf(passwdType)
            );
        }
        return null;
    }
}