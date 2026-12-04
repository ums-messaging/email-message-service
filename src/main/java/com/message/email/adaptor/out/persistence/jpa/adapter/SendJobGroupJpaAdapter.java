package com.message.email.adaptor.out.persistence.jpa.adapter;

import com.message.email.adaptor.out.persistence.jdbc.SendJobGroupJdbcTemplate;
import com.message.email.adaptor.out.persistence.jpa.entity.EmailSendJobEntity;
import com.message.email.adaptor.out.persistence.jpa.entity.SendJobGroupEntity;
import com.message.email.adaptor.out.persistence.jpa.repository.EmailSendRequestJpaRepository;
import com.message.email.adaptor.out.persistence.jpa.repository.SendTargetGroupEventJpaRepository;
import com.message.email.application.group.JobGroupResultUpdateCommand;
import com.message.email.common.code.group.JobGroupStatus;
import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.group.SendJobGroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


@Repository
@RequiredArgsConstructor
public class SendJobGroupJpaAdapter implements SendJobGroupRepository {
    private final EmailSendRequestJpaRepository jobRepository;
    private final SendTargetGroupEventJpaRepository repository;
    private final SendJobGroupJdbcTemplate jdbcTemplate;

    @Override
    @Transactional
    public SendJobGroup save(Long jobId, SendJobGroup jobGroup) {
        EmailSendJobEntity sendJob = jobRepository.findById(jobId).orElseThrow();
        SendJobGroupEntity entity = jobGroup.toEntity();
        entity.assignSendJob(sendJob);
        return repository.save(entity).toDomain();
    }

    @Override
    @Transactional
    public SendJobGroup updateResult(JobGroupResultUpdateCommand command) {
        Long id = jdbcTemplate.updateResult(command);
        return repository.findById(id).orElseThrow().toDomain();
    }

    @Override
    public int updateStateAndResult(Long id, JobGroupStatus status, String resultMessage) {
        return jdbcTemplate.updateStateAndResult(id, status, resultMessage);
    }
}
