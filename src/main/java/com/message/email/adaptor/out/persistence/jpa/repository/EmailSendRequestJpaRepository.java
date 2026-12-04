package com.message.email.adaptor.out.persistence.jpa.repository;

import com.message.email.adaptor.out.persistence.jpa.entity.EmailSendJobEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmailSendRequestJpaRepository extends JpaRepository<EmailSendJobEntity, Long> {
    Optional<EmailSendJobEntity> findBySendRequestId(Long sendRequestId);
    Optional<EmailSendJobEntity> findByIdAndStatus(Long id, String status);
}
