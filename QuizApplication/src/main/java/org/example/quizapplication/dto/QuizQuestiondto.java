package org.example.quizapplication.dto;

import java.util.List;

public class QuizQuestiondto {

    private int id;
    private String question;
    private List<String> options;

    public QuizQuestiondto(int id, String question, List<String> options) {
        this.id = id;
        this.question = question;
        this.options = options;
    }

    // getters only (optional setters)
}
