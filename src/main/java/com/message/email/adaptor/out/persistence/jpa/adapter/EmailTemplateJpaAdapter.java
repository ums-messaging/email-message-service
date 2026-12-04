package com.message.email.adaptor.out.persistence.jpa.adapter;

import com.github.f4b6a3.uuid.UuidCreator;
import com.message.email.adaptor.out.persistence.jpa.entity.EmailTemplateEntity;
import com.message.email.adaptor.out.persistence.jpa.repository.EmailTemplateJpaRepository;
import com.message.email.domain.template.EmailTemplate;
import com.message.email.domain.template.EmailTemplateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;


@Repository
@RequiredArgsConstructor
public class EmailTemplateJpaAdapter implements EmailTemplateRepository {
    private final EmailTemplateJpaRepository repository;

    @Override
    public EmailTemplate save(EmailTemplate template) {
        EmailTemplateEntity entity = repository.save(template.toEntity());
        return entity.toDomain();
    }

    @Override
    public Optional<EmailTemplate> findById(Long id) {
        return repository.findById(id)
                .map(EmailTemplateEntity::toDomain);
    }
 }
