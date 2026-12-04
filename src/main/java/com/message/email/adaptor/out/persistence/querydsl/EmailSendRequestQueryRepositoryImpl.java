package com.message.email.adaptor.out.persistence.querydsl;

import com.message.email.adaptor.out.persistence.jpa.entity.QEmailSendJobEntity;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.message.email.adaptor.out.persistence.jpa.repository.projection.SendRequestReportQueryDto;
import com.message.email.adaptor.out.persistence.jpa.repository.query.EmailSendRequestQueryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import static com.message.email.adaptor.out.persistence.jpa.entity.QEmailSendJobEntity.emailSendJobEntity;
import static com.message.email.adaptor.out.persistence.jpa.entity.QSendTargetErrorEntity.sendTargetErrorEntity;

@Repository
@RequiredArgsConstructor
public class EmailSendRequestQueryRepositoryImpl implements EmailSendRequestQueryRepository {
    private final JPAQueryFactory queryFactory;

    @Override
    public Optional<SendRequestReportQueryDto> countSendRequestReport(Long requestId) {
        SendRequestReportQueryDto projection = queryFactory.select(
                        Projections.constructor(SendRequestReportQueryDto.class,
                                emailSendJobEntity,
                                JPAExpressions.select(sendTargetErrorEntity.count())
                                        .from(sendTargetErrorEntity)
                                        .where(sendTargetErrorEntity.sendRequestId.eq(requestId))
                        )).from(emailSendJobEntity)
                .where(emailSendJobEntity.id.eq(requestId))
                .fetchOne();

        return Optional.ofNullable(projection);
    }
}
