package com.sandra.polls.poll_service.rowmapper;

import com.sandra.polls.poll_service.model.PollAnswer;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PollAnswerRowMapper implements RowMapper<PollAnswer> {
    @Override
    public PollAnswer mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new PollAnswer(
                rs.getLong("id"),
                rs.getLong("user_id"),
                rs.getLong("question_id"),
                rs.getString("selected_option"),
                rs.getTimestamp("answered_at") != null ? rs.getTimestamp("answered_at").toLocalDateTime() : null
        );
    }
}
