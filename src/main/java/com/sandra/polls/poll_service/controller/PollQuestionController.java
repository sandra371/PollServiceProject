package com.sandra.polls.poll_service.controller;

import com.sandra.polls.poll_service.model.PollQuestion;
import com.sandra.polls.poll_service.service.PollQuestionService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/poll-questions")
public class PollQuestionController {

    private final PollQuestionService pollQuestionService;
    private static final Logger logger = LoggerFactory.getLogger(PollQuestionController.class);

    public PollQuestionController(PollQuestionService pollQuestionService) {
        this.pollQuestionService = pollQuestionService;
    }

    @PostMapping
    public ResponseEntity<String> createQuestion(@Valid @RequestBody PollQuestion question) {
        pollQuestionService.createQuestion(question);
        logger.info("Question created: {}", question.getTitle());
        return ResponseEntity.ok("Question created successfully");
    }

    @GetMapping
    public ResponseEntity<List<PollQuestion>> getAllQuestions() {
        return ResponseEntity.ok(pollQuestionService.getAllQuestions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PollQuestion> getQuestionById(@PathVariable Long id) {
        PollQuestion question = pollQuestionService.getQuestionById(id);
        if (question != null) {
            return ResponseEntity.ok(question);
        }
        logger.warn("Question not found for id {}", id);
        return ResponseEntity.status(404).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateQuestion(
            @PathVariable Long id,
            @Valid @RequestBody PollQuestion question) {

        PollQuestion updatedQuestion = new PollQuestion(
                id,
                question.getTitle(),
                question.getOptionA(),
                question.getOptionB(),
                question.getOptionC(),
                question.getOptionD()
        );
        pollQuestionService.updateQuestion(updatedQuestion);
        logger.info("Question updated for id {}", id);
        return ResponseEntity.ok("Question updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Long id) {
        pollQuestionService.deleteQuestion(id);
        logger.info("Question deleted for id {}", id);
        return ResponseEntity.ok("Question deleted successfully");
    }
}