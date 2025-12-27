package com.sandra.polls.poll_service.repository;

import com.sandra.polls.poll_service.model.PollQuestion;
import com.sandra.polls.poll_service.rowmapper.PollQuestionRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class PollQuestionRepository {
    private final JdbcTemplate jdbcTemplate;

    public PollQuestionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int createQuestion(PollQuestion question) {
        String sql = "INSERT INTO poll_questions (title, option_a, option_b, option_c, option_d) VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, question.getTitle(), question.getOptionA(), question.getOptionB(), question.getOptionC(), question.getOptionD());
    }

    public List<PollQuestion> getAllQuestions() {
        String sql = "SELECT * FROM poll_questions";
        return jdbcTemplate.query(sql, new PollQuestionRowMapper());
    }

    public PollQuestion getQuestionById(Long id) {
        String sql = "SELECT * FROM poll_questions WHERE id=?";
        List<PollQuestion> list = jdbcTemplate.query(sql, new PollQuestionRowMapper(), id);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public int updateQuestion(PollQuestion question) {
        String sql = "UPDATE poll_questions SET title=?, option_a=?, option_b=?, option_c=?, option_d=? WHERE id=?";
        return jdbcTemplate.update(sql, question.getTitle(), question.getOptionA(), question.getOptionB(), question.getOptionC(), question.getOptionD(), question.getId());
    }

    public int deleteQuestion(Long id) {
        String sql = "DELETE FROM poll_questions WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }
}