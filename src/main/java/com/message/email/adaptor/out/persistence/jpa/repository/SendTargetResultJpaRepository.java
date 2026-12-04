package com.message.email.adaptor.out.persistence.jpa.repository;

import com.message.email.adaptor.out.persistence.jpa.entity.SendTargetResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SendTargetResultJpaRepository extends JpaRepository<SendTargetResultEntity, Long> {
    List<SendTargetResultEntity> findBySendJobId(Long jobId);
}
