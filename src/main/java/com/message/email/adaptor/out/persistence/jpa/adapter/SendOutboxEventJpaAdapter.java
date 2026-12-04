package com.message.email.adaptor.out.persistence.jpa.adapter;

import com.message.email.adaptor.out.persistence.jdbc.SendOutboxEventJdbcTemplate;
import com.message.email.adaptor.out.persistence.jpa.entity.SendOutboxEventEventEntity;
import com.message.email.adaptor.out.persistence.jpa.repository.SendOutboxEventJpaRepository;
import com.message.email.domain.outbox.SendOutboxEvent;
import com.message.email.domain.outbox.SendOutboxEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.List;

@Slf4j
@Repository
@RequiredArgsConstructor
public class SendOutboxEventJpaAdapter implements SendOutboxEventRepository {
    private final SendOutboxEventJpaRepository repository;
    private final SendOutboxEventJdbcTemplate jdbcTemplate;

    @Override
    public List<SendOutboxEvent> saveAll(List<SendOutboxEvent> eventList) {
        List<SendOutboxEventEventEntity> entityList = eventList.stream()
                .map(SendOutboxEvent::toEntity)
                .toList();
        return repository.saveAll(entityList)
                .stream().map(SendOutboxEventEventEntity::toDomain)
                .toList();
    }

    @Override
    public List<SendOutboxEvent> findByStatus(String status) {
        List<SendOutboxEventEventEntity> entityList = repository.findByStatus(status);
        return entityList.stream()
                .map(SendOutboxEvent::fromEntity)
                .toList();
    }

    @Override
    public void incrementRetryCount(SendOutboxEvent event) {
        int updateResult = jdbcTemplate.updatePublishResult(event.id(), event.status(), event.retryCount() + 1);
        if(updateResult == 0) {
            log.error("update.retry.error");
        }
    }

    @Override
    public void updateStatus(SendOutboxEvent event, String status) {
        int updateResult = jdbcTemplate.updatePublishResult(event.id(), status, event.retryCount());
        if(updateResult == 0) {
            log.error("update.status.error");
        }

    }
}
