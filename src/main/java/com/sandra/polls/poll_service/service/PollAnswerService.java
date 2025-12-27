package com.sandra.polls.poll_service.service;

import com.sandra.polls.poll_service.model.PollAnswer;
import java.util.List;
import java.util.Map;

public interface PollAnswerService {
    int saveAnswer(PollAnswer answer);
    List<PollAnswer> getAnswersByUserId(Long userId);
    List<PollAnswer> getAnswersByQuestionId(Long questionId);
    int updateAnswer(PollAnswer answer);
    int deleteAnswer(Long id);
    int deleteAnswersByQuestionId(Long questionId);
    int deleteAnswersByUserId(Long userId);

    Map<String, Integer> getOptionCountsByQuestionId(Long questionId);
    int getTotalAnswersByQuestionId(Long questionId);
    int getTotalQuestionsAnsweredByUser(Long userId);
    Map<Long, Map<String, Integer>> getAllQuestionsStatistics();
}