package com.sandra.polls.poll_service.controller;

import com.sandra.polls.poll_service.model.PollAnswer;
import com.sandra.polls.poll_service.service.PollAnswerService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/poll-answers")
public class PollAnswerController {

    private final PollAnswerService pollAnswerService;
    private static final Logger logger = LoggerFactory.getLogger(PollAnswerController.class);

    public PollAnswerController(PollAnswerService pollAnswerService) {
        this.pollAnswerService = pollAnswerService;
    }

    @PostMapping()
    public ResponseEntity<String> submitAnswer(@Valid @RequestBody PollAnswer answer) {
        try {
            pollAnswerService.saveAnswer(answer);
            logger.info("Answer submitted for userId {} and questionId {}", answer.getUserId(), answer.getQuestionId());
            return ResponseEntity.status(HttpStatus.CREATED).body("Answer submitted successfully");
        } catch (IllegalArgumentException e) {
            logger.warn("Failed to submit answer: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PollAnswer>> getAnswersByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(pollAnswerService.getAnswersByUserId(userId));
    }

    @GetMapping("/user/{userId}/answers")
    public ResponseEntity<Map<Long, String>> getUserAnswersMap(@PathVariable Long userId) {
        List<PollAnswer> answers = pollAnswerService.getAnswersByUserId(userId);
        Map<Long, String> map = new HashMap<>();
        for (PollAnswer ans : answers) {
            map.put(ans.getQuestionId(), ans.getSelectedOption());
        }
        return ResponseEntity.ok(map);
    }

    @GetMapping("/question/{questionId}")
    public ResponseEntity<List<PollAnswer>> getAnswersByQuestionId(@PathVariable Long questionId) {
        return ResponseEntity.ok(pollAnswerService.getAnswersByQuestionId(questionId));
    }

    @GetMapping("/statistics/question/{questionId}")
    public ResponseEntity<Map<String, Integer>> getOptionCounts(@PathVariable Long questionId) {
        return ResponseEntity.ok(pollAnswerService.getOptionCountsByQuestionId(questionId));
    }

    @GetMapping("/statistics/question/{questionId}/total")
    public ResponseEntity<Integer> getTotalAnswers(@PathVariable Long questionId) {
        return ResponseEntity.ok(pollAnswerService.getTotalAnswersByQuestionId(questionId));
    }

    @GetMapping("/statistics/user/{userId}/totalQuestions")
    public ResponseEntity<Integer> getTotalQuestionsAnsweredByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(pollAnswerService.getTotalQuestionsAnsweredByUser(userId));
    }

    @GetMapping("/statistics/all")
    public ResponseEntity<Map<Long, Map<String, Integer>>> getAllQuestionsStatistics() {
        return ResponseEntity.ok(pollAnswerService.getAllQuestionsStatistics());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateAnswer(@PathVariable Long id, @Valid @RequestBody PollAnswer answer) {
        answer.setId(id);
        pollAnswerService.updateAnswer(answer);
        logger.info("Answer updated for id {}", id);
        return ResponseEntity.ok("Answer updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAnswer(@PathVariable Long id) {
        int rows = pollAnswerService.deleteAnswer(id);
        if (rows > 0) {
            logger.info("Answer deleted for id {}", id);
            return ResponseEntity.ok("Answer deleted successfully");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Answer not found.");
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteAnswersByUserId(@PathVariable Long userId) {
        pollAnswerService.deleteAnswersByUserId(userId);
        return ResponseEntity.noContent().build();
    }
}