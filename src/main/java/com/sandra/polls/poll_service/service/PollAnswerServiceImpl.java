package com.sandra.polls.poll_service.service;

import com.sandra.polls.poll_service.client.UserClient;
import com.sandra.polls.poll_service.model.PollAnswer;
import com.sandra.polls.poll_service.model.PollQuestion;
import com.sandra.polls.poll_service.repository.PollAnswerRepository;
import com.sandra.polls.poll_service.repository.PollQuestionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PollAnswerServiceImpl implements PollAnswerService {

    private final PollAnswerRepository repository;
    private final PollQuestionRepository questionRepository;
    private final UserClient userClient;
    private static final Logger logger = LoggerFactory.getLogger(PollAnswerServiceImpl.class);

    public PollAnswerServiceImpl(PollAnswerRepository repository, PollQuestionRepository questionRepository, UserClient userClient) {
        this.repository = repository;
        this.questionRepository = questionRepository;
        this.userClient = userClient;
    }

    @Override
    public int saveAnswer(PollAnswer answer) {
        if (!userClient.existsById(answer.getUserId())) {
            throw new IllegalArgumentException("User with id " + answer.getUserId() + " does not exist");
        }

        PollQuestion question = questionRepository.getQuestionById(answer.getQuestionId());
        if (question == null) {
            throw new IllegalArgumentException("Question with id " + answer.getQuestionId() + " does not exist");
        }

        String selected = answer.getSelectedOption().toLowerCase();
        if (!selected.equals("a") && !selected.equals("b") && !selected.equals("c") && !selected.equals("d")) {
            throw new IllegalArgumentException("Invalid selectedOption: " + selected);
        }

        logger.info("Saving answer for userId {} and questionId {}", answer.getUserId(), answer.getQuestionId());
        return repository.saveAnswer(answer);
    }

    @Override
    public List<PollAnswer> getAnswersByUserId(Long userId) {
        return repository.getAnswersByUserId(userId);
    }

    @Override
    public List<PollAnswer> getAnswersByQuestionId(Long questionId) {
        return repository.getAnswersByQuestionId(questionId);
    }

    @Override
    public int updateAnswer(PollAnswer answer) {
        return repository.updateAnswer(answer);
    }

    @Override
    public int deleteAnswer(Long id) {
        return repository.deleteAnswer(id);
    }

    @Override
    public int deleteAnswersByQuestionId(Long questionId) {
        return repository.deleteAnswersByQuestionId(questionId);
    }

    @Override
    public int deleteAnswersByUserId(Long userId) {
        return repository.deleteAnswersByUserId(userId);
    }

    @Override
    public Map<String, Integer> getOptionCountsByQuestionId(Long questionId) {
        List<PollAnswer> answers = repository.getAnswersByQuestionId(questionId);
        Map<String, Integer> counts = new HashMap<>();
        counts.put("a", 0);
        counts.put("b", 0);
        counts.put("c", 0);
        counts.put("d", 0);

        for (PollAnswer answer : answers) {
            String opt = answer.getSelectedOption().toLowerCase();
            counts.put(opt, counts.getOrDefault(opt, 0) + 1);
        }
        return counts;
    }

    @Override
    public int getTotalAnswersByQuestionId(Long questionId) {
        return repository.getAnswersByQuestionId(questionId).size();
    }

    @Override
    public int getTotalQuestionsAnsweredByUser(Long userId) {
        return repository.getAnswersByUserId(userId).size();
    }

    @Override
    public Map<Long, Map<String, Integer>> getAllQuestionsStatistics() {
        List<PollQuestion> questions = questionRepository.getAllQuestions();
        Map<Long, Map<String, Integer>> stats = new HashMap<>();
        for (PollQuestion q : questions) {
            stats.put(q.getId(), getOptionCountsByQuestionId(q.getId()));
        }
        return stats;
    }
}