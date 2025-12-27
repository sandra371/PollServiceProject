package com.sandra.polls.poll_service.service;

import com.sandra.polls.poll_service.model.PollQuestion;
import com.sandra.polls.poll_service.repository.PollQuestionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PollQuestionServiceImpl implements PollQuestionService {

    private final PollQuestionRepository repository;
    private final PollAnswerService pollAnswerService ;
    private static final Logger logger = LoggerFactory.getLogger(PollQuestionServiceImpl.class);

    public PollQuestionServiceImpl(PollQuestionRepository repository, PollAnswerService pollAnswerService) {
        this.repository = repository;
        this.pollAnswerService = pollAnswerService;
    }

    @Override
    public int createQuestion(PollQuestion question) {
        logger.info("Creating question: {}", question.getTitle());
        return repository.createQuestion(question);
    }

    @Override
    public List<PollQuestion> getAllQuestions() {
        return repository.getAllQuestions();
    }

    @Override
    public PollQuestion getQuestionById(Long id) {
        return repository.getQuestionById(id);
    }

    @Override
    public int updateQuestion(PollQuestion question) {
        logger.info("Updating question id: {}", question.getId());
        return repository.updateQuestion(question);
    }

    @Override
    public int deleteQuestion(Long id) {
        pollAnswerService.deleteAnswersByQuestionId(id);

        logger.info("Deleting question id: {}", id);
        return repository.deleteQuestion(id);
    }
}