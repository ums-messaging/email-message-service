package com.message.email.adaptor.out.persistence.jpa.adapter;

import com.message.email.adaptor.out.persistence.jdbc.SendTargetResultJdbcTemplate;
import com.message.email.adaptor.out.persistence.jpa.entity.SendTargetResultEntity;
import com.message.email.adaptor.out.persistence.jpa.repository.SendTargetResultJpaRepository;
import com.message.email.adaptor.out.persistence.jpa.repository.query.SendTargetResultQueryRepository;
import com.message.email.adaptor.out.persistence.querydsl.dto.SendTargetResultGroupDto;
import com.message.email.application.result.SendTargetResultUploadResult;
import com.message.email.domain.target.SendTargetResult;
import com.message.email.domain.target.SendTargetResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class SendTargetResultJpaAdapter implements SendTargetResultRepository {
    private final SendTargetResultJpaRepository repository;
    private final SendTargetResultQueryRepository queryRepository;
    private final SendTargetResultJdbcTemplate jdbcTemplate;

    @Override
    public SendTargetResult save(SendTargetResult result) {
        jdbcTemplate.save(result.getJobId(), result.getGroupId(), result.toEntity());
        return result;
    }

    @Override
    public List<SendTargetResult> findByJobId(Long jobId) {
        List<SendTargetResultEntity> findList = repository.findBySendJobId(jobId);
        return findList.stream()
                .map(SendTargetResultEntity::toDomain)
                .toList();
    }
}
