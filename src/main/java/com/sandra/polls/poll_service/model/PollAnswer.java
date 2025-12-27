package com.sandra.polls.poll_service.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class PollAnswer {
    private Long id;

    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message = "questionId is required")
    private Long questionId;

    @NotBlank(message = "selectedOption is required")
    private String selectedOption;

    private LocalDateTime answeredAt;

    public PollAnswer() {}

    public PollAnswer(Long id, Long userId, Long questionId, String selectedOption, LocalDateTime answeredAt) {
        this.id = id;
        this.userId = userId;
        this.questionId = questionId;
        this.selectedOption = selectedOption;
        this.answeredAt = answeredAt;
    }

    public Long getId() {
        return this.id;
    }
    public Long getUserId() {
        return this.userId;
    }
    public Long getQuestionId() {
        return this.questionId;
    }
    public String getSelectedOption() {
        return this.selectedOption;
    }
    public LocalDateTime getAnsweredAt() {
        return this.answeredAt;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }
    public void setSelectedOption(String selectedOption) {
        this.selectedOption = selectedOption;
    }
    public void setAnsweredAt(LocalDateTime answeredAt) {
        this.answeredAt = answeredAt;
    }

}