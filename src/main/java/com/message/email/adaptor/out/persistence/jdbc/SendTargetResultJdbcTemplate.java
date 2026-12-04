package com.message.email.adaptor.out.persistence.jdbc;

import com.message.email.adaptor.out.persistence.jpa.entity.SendTargetResultEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Repository
@RequiredArgsConstructor
public class SendTargetResultJdbcTemplate {
    private final JdbcTemplate jdbcTemplate;

    public void save(Long jobId, Long groupId, SendTargetResultEntity entity){
        String sql = """
                    insert into send_target_result (
                        id, 
                        group_id, 
                        email, 
                        send_step,
                        result_code,
                        result_message,
                        sent_at, 
                        created_at,
                        job_id)
                    values(?, ?, ?, ?, ? , ?, ?, ?, ?) 
                """;
        jdbcTemplate.update(sql, ps -> {
            int i=1;
            ps.setLong(i++, entity.getId());
            ps.setLong(i++, groupId);
            ps.setString(i++, entity.getEmail());
            ps.setString(i++, entity.getSendStep());
            ps.setString(i++, entity.getResultCode());
            ps.setString(i++, entity.getResultMessage());
            ps.setTimestamp(i++, Timestamp.valueOf(entity.getSentAt()));
            ps.setTimestamp(i++, Timestamp.valueOf(LocalDateTime.now()));
            ps.setLong(i++, jobId);
        });
    }
}
