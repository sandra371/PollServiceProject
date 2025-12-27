package com.sandra.polls.poll_service.repository;

import com.sandra.polls.poll_service.model.PollAnswer;
import com.sandra.polls.poll_service.rowmapper.PollAnswerRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PollAnswerRepository {

    private final JdbcTemplate jdbcTemplate;

    public PollAnswerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveAnswer(PollAnswer answer) {
        String sql = "INSERT INTO poll_answers (user_id, question_id, selected_option, answered_at) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql, answer.getUserId(), answer.getQuestionId(), answer.getSelectedOption(), answer.getAnsweredAt());
    }

    public List<PollAnswer> getAnswersByUserId(Long userId) {
        String sql = "SELECT * FROM poll_answers WHERE user_id=?";
        return jdbcTemplate.query(sql, new PollAnswerRowMapper(), userId);
    }

    public List<PollAnswer> getAnswersByQuestionId(Long questionId) {
        String sql = "SELECT * FROM poll_answers WHERE question_id=?";
        return jdbcTemplate.query(sql, new PollAnswerRowMapper(), questionId);
    }

    public int updateAnswer(PollAnswer answer) {
        String sql = "UPDATE poll_answers SET user_id=?, question_id=?, selected_option=?, answered_at=? WHERE id=?";
        return jdbcTemplate.update(sql, answer.getUserId(), answer.getQuestionId(), answer.getSelectedOption(), answer.getAnsweredAt(), answer.getId());
    }

    public int deleteAnswer(Long id) {
        String sql = "DELETE FROM poll_answers WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }

    public int deleteAnswersByQuestionId(Long questionId) {
        String sql = "DELETE FROM poll_answers WHERE question_id=?";
        return jdbcTemplate.update(sql, questionId);
    }

    public int deleteAnswersByUserId(Long userId) {
        String sql = "DELETE FROM poll_answers WHERE user_id=?";
        return jdbcTemplate.update(sql, userId);
    }

}