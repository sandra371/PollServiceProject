package com.sandra.polls.poll_service.service;

import com.sandra.polls.poll_service.model.PollQuestion;

import java.util.List;

public interface PollQuestionService {
    int createQuestion(PollQuestion question);
    List<PollQuestion> getAllQuestions();
    PollQuestion getQuestionById(Long id);
    int updateQuestion(PollQuestion question);
    int deleteQuestion(Long id);
}
