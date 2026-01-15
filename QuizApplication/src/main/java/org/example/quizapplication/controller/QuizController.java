package org.example.quizapplication.controller;

import org.example.quizapplication.dto.QuizQuestiondto;
import org.example.quizapplication.dto.QuizResultResponse;
import org.example.quizapplication.dto.QuizSubmitRequest;
import org.example.quizapplication.model.QuizQuestion;
import org.example.quizapplication.service.QuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/quiz")
public class QuizController {
    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    // GET QUESTIONS
    @GetMapping("/questions")
    public ResponseEntity<List<QuizQuestiondto>> getQuestions() {
        return ResponseEntity.ok(service.getQuizQuestions());
    }


    // SUBMIT QUIZ
    @PostMapping("/submit")
    public ResponseEntity<QuizResultResponse> submitQuiz(
            @RequestBody QuizSubmitRequest request) {

        return ResponseEntity.ok(service.submitQuiz( request));
    }

    // ADD QUESTION (ADMIN)
    @PostMapping("/question")
    public ResponseEntity<?> addQuestion(@RequestBody QuizQuestion question) {
        service.addQuestion(question);
        return new ResponseEntity<>("Question added successfully", HttpStatus.CREATED);
    }
}

