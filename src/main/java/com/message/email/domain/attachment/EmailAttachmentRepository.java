package com.message.email.domain.attachment;

import com.message.email.adaptor.out.persistence.jpa.entity.EmailAttachmentEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EmailAttachmentRepository {
    void save(EmailAttachmentEntity attachment);
    Optional<EmailAttachment> findById(Long id);
    List<EmailAttachment> saveAll(Long messageId, List<EmailAttachment> attachment);
}
