package com.message.email.adaptor.out.persistence.jdbc;

import com.message.email.adaptor.out.persistence.jpa.entity.SendJobGroupEntity;
import com.message.email.application.group.JobGroupResultUpdateCommand;
import com.message.email.common.code.group.JobGroupStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class SendJobGroupJdbcTemplate {
    private final JdbcTemplate jdbcTemplate;

    public Long updateResult(JobGroupResultUpdateCommand command) {
        String sql = """
                    update send_job_group
                    set status = ?, result_code = ?, result_message = ?
                    where id = ?
                """;
        jdbcTemplate.update(sql,
                (ps -> {
                    int i = 1;
                    ps.setString(i++, command.status());
                    ps.setString(i++, command.resultCode());
                    ps.setString(i++, command.resultMessage());
                    ps.setLong(i++, command.id());
                })
        );
        return command.id();
    }

    public int updateStateAndResult(Long id, JobGroupStatus status, String resultMessage) {
        return jdbcTemplate.update(SendJobGroupSql.UPDATE_STATE_AND_RESULT.sql(),
                (ps -> {
                    int i = 1;
                    ps.setString(i++, status.code());
                    ps.setString(i++, resultMessage);
                    ps.setLong(i++, id);
                })
        );

    }
}
