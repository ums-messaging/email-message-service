package com.message.email.adaptor.out.persistence.jpa.adapter;

import com.message.email.adaptor.out.persistence.jdbc.EmailSendRequestJdbcTemplate;
import com.message.email.adaptor.out.persistence.jpa.entity.EmailAttachmentEntity;
import com.message.email.adaptor.out.persistence.jpa.entity.EmailSendMessageEntity;
import com.message.email.adaptor.out.persistence.jpa.entity.EmailSendJobEntity;
import com.message.email.adaptor.out.persistence.jpa.repository.EmailSendMessageJpaRepository;
import com.message.email.adaptor.out.persistence.jpa.repository.EmailSendRequestJpaRepository;
import com.message.email.adaptor.out.persistence.jpa.repository.query.EmailSendRequestQueryRepository;
import com.message.email.application.requests.result.SendRequestQueryResult;
import com.message.email.domain.attachment.EmailAttachment;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.requests.EmailSendJobRepository;
import com.message.email.domain.template.EmailTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EmailSendJobJpaAdapter implements EmailSendJobRepository {
    private final EmailSendMessageJpaRepository messageRepository;
    private final EmailSendRequestJpaRepository repository;

    @Override
    public EmailSendJob save(EmailSendJob job) {
        EmailSendMessageEntity message = messageRepository.findById(job.messageId())
                .orElseThrow();

        EmailSendJobEntity entity = job.toEntity();
        entity.assignSendMessage(message);
        EmailSendJobEntity saved = repository.save(entity);

        return saved.toDomain();
    }

    @Override
    public Optional<EmailSendJob> findById(Long id) {
        return repository.findById(id)
                .map(EmailSendJobEntity::toDomain);
    }

    @Override
    public Optional<SendRequestQueryResult> findByIdForSendRequest(Long id) {
        EmailSendJobEntity entity = repository.findBySendRequestId(id).orElseThrow();
        EmailSendMessageEntity message = entity.getMessage();
        EmailTemplate template = message.getTemplate().toDomain();
        List<EmailAttachment> attachments = message.getAttachmentList().stream()
                .map(EmailAttachmentEntity::toDomain)
                .toList();

        return Optional.ofNullable(entity)
                .map(v -> SendRequestQueryResult.of(
                        v.toDomain(),
                        message.toDomain(),
                        template,
                        attachments)
                );
    }

    @Override
    @Transactional
    public void updateStatus(EmailSendJob job) {
        EmailSendJobEntity entity = repository.findById(job.id()).orElseThrow();
        entity.updateStatus(job);
    }
}
