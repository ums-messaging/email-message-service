package com.message.email.adaptor.out.persistence.jdbc;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Repository
@RequiredArgsConstructor
public class SendOutboxEventJdbcTemplate {
    private final JdbcTemplate jdbcTemplate;

    public int updatePublishResult(Long id, String status, int retryCount) {
        String sql = """
                update send_outbox_event
                set status = ?, retry_count = ?, published_at = ?
                where id = ?
                """;
        return jdbcTemplate.update(sql, ps -> {
           int i= 1;
           ps.setString(i++, status);
           ps.setInt(i++, retryCount);
           ps.setTimestamp(i++, Timestamp.valueOf(LocalDateTime.now()));
           ps.setLong(i++, id);
        });
    }
}
