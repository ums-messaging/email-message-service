package com.message.email.domain.outbox;

import java.util.List;

public interface SendOutboxEventRepository {
    List<SendOutboxEvent> saveAll(List<SendOutboxEvent> events);
    List<SendOutboxEvent> findByStatus(String status);
    void incrementRetryCount(SendOutboxEvent event);
    void updateStatus(SendOutboxEvent v, String error);
}
