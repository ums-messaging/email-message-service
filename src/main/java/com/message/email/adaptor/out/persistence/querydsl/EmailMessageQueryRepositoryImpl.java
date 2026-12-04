package com.message.email.adaptor.out.persistence.querydsl;

import com.querydsl.jpa.impl.JPAQueryFactory;
import com.message.email.adaptor.out.persistence.jpa.entity.EmailSendMessageEntity;
import com.message.email.adaptor.out.persistence.jpa.entity.QEmailSendMessageEntity;
import com.message.email.adaptor.out.persistence.jpa.entity.QEmailTemplateEntity;
import com.message.email.adaptor.out.persistence.jpa.repository.query.EmailMessageQueryRepository;
import com.message.email.adaptor.out.persistence.querydsl.mapper.SendMessageQueryMapper;
import com.message.email.application.message.query.result.SendMessageQueryResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

import static com.message.email.adaptor.out.persistence.jpa.entity.QEmailSendMessageEntity.emailSendMessageEntity;
import static com.message.email.adaptor.out.persistence.jpa.entity.QEmailTemplateEntity.emailTemplateEntity;


@Component
@RequiredArgsConstructor
public class EmailMessageQueryRepositoryImpl implements EmailMessageQueryRepository {
    private final SendMessageQueryMapper mapper;
    private final JPAQueryFactory queryFactory;

    @Override
    public Optional<SendMessageQueryResult> findWithTemplateById(Long messageId) {
        QEmailSendMessageEntity sendMessage = emailSendMessageEntity;
        QEmailTemplateEntity template = emailTemplateEntity;

        EmailSendMessageEntity findMessage = queryFactory.selectFrom(sendMessage)
                .join(sendMessage.template, template)
                .fetchJoin()
                .where(sendMessage.id.eq(messageId))
                .fetchOne();

        return Optional.ofNullable(findMessage)
                .map(v -> mapper.toMessageWithTemplate(v));
    }
}
