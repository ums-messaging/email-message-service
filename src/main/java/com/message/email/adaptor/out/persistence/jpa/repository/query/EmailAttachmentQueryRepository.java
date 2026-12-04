package com.message.email.adaptor.out.persistence.jpa.repository.query;

import com.message.email.domain.attachment.EmailAttachment;

import java.util.List;
import java.util.UUID;

public interface EmailAttachmentQueryRepository {
    List<EmailAttachment> findListByMessageId(Long messageId);
}
