package com.message.email.adaptor.out.persistence.jpa.repository;

import com.message.email.adaptor.out.persistence.jpa.entity.SendJobGroupEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SendTargetGroupEventJpaRepository extends JpaRepository<SendJobGroupEntity, Long> {
}