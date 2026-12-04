package com.message.email.adaptor.out.persistence.jdbc;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum SendJobGroupSql {
    UPDATE_STATE_AND_RESULT("""
            update send_job_group
                    set status = ?, result_message = ?
                    where id = ?
            """)

    ;
    private final String sql;

    public String sql() {
        return this.sql;
    }
}
