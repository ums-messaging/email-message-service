package com.message.email.adaptor.out.persistence.jpa.adapter;

import com.message.email.adaptor.out.persistence.jpa.entity.JobGroupMessageEntity;
import com.message.email.adaptor.out.persistence.jpa.entity.SendJobGroupEntity;
import com.message.email.adaptor.out.persistence.jpa.repository.JobGroupMessageJpaRepository;
import com.message.email.adaptor.out.persistence.jpa.repository.SendTargetGroupEventJpaRepository;
import com.message.email.domain.group.JobGroupMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;


@Repository
@RequiredArgsConstructor
public class JobGroupMessageJpaAdapter implements JobGroupMessageRepository {
    private final SendTargetGroupEventJpaRepository groupRepository;
    private final JobGroupMessageJpaRepository repository;

    @Override
    public String save(Long id, String message) {
        SendJobGroupEntity group = groupRepository.findById(id).orElseThrow();
        JobGroupMessageEntity entity = JobGroupMessageEntity.of(group, message);
        entity.assignSendJobGroup(group);
        JobGroupMessageEntity saved = repository.save(entity);
        return saved.getMessage();
    }
}
