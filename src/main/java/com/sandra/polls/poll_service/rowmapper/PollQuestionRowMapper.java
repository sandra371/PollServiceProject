package com.sandra.polls.poll_service.rowmapper;

import com.sandra.polls.poll_service.model.PollQuestion;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PollQuestionRowMapper implements RowMapper<PollQuestion> {
    @Override
    public PollQuestion mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new PollQuestion(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("option_a"),
                rs.getString("option_b"),
                rs.getString("option_c"),
                rs.getString("option_d")
        );
    }
}
