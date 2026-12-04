package com.message.email.adaptor.out.persistence.jpa.adapter;

import com.message.email.adaptor.out.persistence.jpa.entity.EmailSendMessageEntity;
import com.message.email.adaptor.out.persistence.jpa.entity.EmailTemplateEntity;
import com.message.email.adaptor.out.persistence.jpa.repository.EmailSendMessageJpaRepository;
import com.message.email.adaptor.out.persistence.jpa.repository.EmailTemplateJpaRepository;
import com.message.email.domain.message.EmailSendMessage;
import com.message.email.domain.message.EmailSendMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class EmailSendMessageJpaAdapter implements EmailSendMessageRepository {
    private final EmailTemplateJpaRepository templateRepository;
    private final EmailSendMessageJpaRepository repository;

    @Override
    public EmailSendMessage save(EmailSendMessage message) {
        EmailTemplateEntity template = templateRepository.findById(message.getTemplateId()).orElseThrow();
        EmailSendMessageEntity entity = message.toEntity();
        entity.assignTemplate(template);
        EmailSendMessageEntity saved = repository.save(entity);

        return saved.toDomain();
    }

    @Override
    public Optional<EmailSendMessage> findById(Long id) {
        return repository.findById(id)
                .map(EmailSendMessageEntity::toDomain);
    }
}