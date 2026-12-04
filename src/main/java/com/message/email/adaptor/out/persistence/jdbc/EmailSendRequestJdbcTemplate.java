package com.message.email.adaptor.out.persistence.jdbc;

import com.message.email.domain.job.EmailSendJob;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
@RequiredArgsConstructor
public class EmailSendRequestJdbcTemplate {
    private final JdbcTemplate jdbcTemplate;

    public EmailSendJob updateStatus(EmailSendJob job) {
        String sql = """
                    UPDATE email_send_request
                    SET status = ?,
                        send_started_at = ?,
                        send_ended_at = ?
                    WHERE id = ?
                """;
        jdbcTemplate.update(sql,
                job.state().code(),
                job.sendStartedAt(),
                job.sendEndedAt(),
                job.id()
        );
        return job;
    }
}
