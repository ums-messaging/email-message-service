package com.message.email.adaptor.out.persistence.querydsl;

import com.message.email.adaptor.out.persistence.jpa.repository.query.SendTargetResultQueryRepository;
import com.message.email.adaptor.out.persistence.querydsl.dto.SendTargetResultGroupDto;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import static com.message.email.adaptor.out.persistence.jpa.entity.QSendTargetResultEntity.sendTargetResultEntity;

@Repository
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SendTargetResultQueryRepositoryImpl implements SendTargetResultQueryRepository {
    private final JPAQueryFactory queryFactory;

    public List<SendTargetResultGroupDto> findBySendRequestIdGroupByResultCode(Long sendRequestId) {
        return queryFactory.select(
                Projections.constructor(
                        SendTargetResultGroupDto.class,
                        sendTargetResultEntity.resultCode,
                        sendTargetResultEntity.count()
                )
        ).from(sendTargetResultEntity)
                .where(sendTargetResultEntity.sendJob.id.eq(sendRequestId))
                .groupBy(sendTargetResultEntity.resultCode)
                .fetch();
    }
}
