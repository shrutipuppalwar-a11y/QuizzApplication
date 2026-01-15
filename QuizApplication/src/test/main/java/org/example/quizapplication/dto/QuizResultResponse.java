package org.example.quizapplication.dto;

import java.util.List;

public class QuizResultResponse {
    private int id;
    private String question;
    private List<String> options;

    public QuizResultResponse(int id, String question, List<String> options) {
        this.id = id;
        this.question = question;
        this.options = options;
    }

    public QuizResultResponse(int score, int total) {
    }

    public int getId() { return id; }
    public String getQuestion() { return question; }
    public List<String> getOptions() { return options; }
}
