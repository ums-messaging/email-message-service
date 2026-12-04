package com.message.email.adaptor.out.persistence.jpa.repository;

import com.message.email.adaptor.out.persistence.jpa.entity.JobGroupMessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobGroupMessageJpaRepository extends JpaRepository<JobGroupMessageEntity, Long> {
}
