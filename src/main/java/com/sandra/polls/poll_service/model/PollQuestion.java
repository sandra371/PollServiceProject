package com.sandra.polls.poll_service.model;
import jakarta.validation.constraints.NotBlank;

public class PollQuestion {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Option A is required")
    private String optionA;

    @NotBlank(message = "Option B is required")
    private String optionB;

    @NotBlank(message = "Option C is required")
    private String optionC;

    @NotBlank(message = "Option D is required")
    private String optionD;

    public PollQuestion() {}

    public PollQuestion(Long id, String title, String optionA, String optionB, String optionC, String optionD) {
        this.id = id;
        this.title = title;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
    }

    public Long getId() {
        return this.id;
    }
    public String getTitle() {
        return this.title;
    }
    public String getOptionA() {
        return this.optionA;
    }
    public String getOptionB() {
        return this.optionB;
    }
    public String getOptionC() {
        return this.optionC;
    }
    public String getOptionD() {
        return this.optionD;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setOptionA(String optionA) {
        this.optionA = optionA;
    }
    public void setOptionB(String optionB) {
        this.optionB = optionB;
    }
    public void setOptionC(String optionC) {
        this.optionC = optionC;
    }
    public void setOptionD(String optionD) {
        this.optionD = optionD;
    }
}



