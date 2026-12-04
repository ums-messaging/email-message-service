package com.message.email.adaptor.out.persistence.jpa.repository;


import com.message.email.adaptor.out.persistence.jpa.entity.SendOutboxEventEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SendOutboxEventJpaRepository extends JpaRepository<SendOutboxEventEventEntity, Long> {
    List<SendOutboxEventEventEntity> findByStatus(String status);
}
