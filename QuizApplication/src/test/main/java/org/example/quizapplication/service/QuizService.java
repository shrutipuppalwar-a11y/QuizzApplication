package org.example.quizapplication.service;

import org.example.quizapplication.dto.QuizQuestiondto;
import org.example.quizapplication.dto.QuizResultResponse;
import org.example.quizapplication.dto.QuizSubmitRequest;
import org.example.quizapplication.model.QuizQuestion;
import org.example.quizapplication.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuizService {

    private final QuizRepository repository;

    public QuizService(QuizRepository repository) {
        this.repository = repository;
    }

    // GET questions (without correct answers)
    public List<QuizQuestiondto> getQuizQuestions() {

        List<QuizQuestion> questions = repository.findAll();
        List<QuizQuestiondto> dtoList = new ArrayList<>();

        return questions.stream()
                .map(q -> new QuizQuestiondto(
                        q.getId(),
                        q.getQuestion(),
                        List.of(
                                q.getOptionA(),
                                q.getOptionB(),
                                q.getOptionC(),
                                q.getOptionD()
                        )
                ))
                .collect(Collectors.toList());

    }

    // Submit quiz
    public QuizResultResponse submitQuiz(QuizSubmitRequest request) {
        int score = 0;
        int total = request.getAnswers().size();

        for (Map.Entry<Integer, String> entry : request.getAnswers().entrySet()) {
            QuizQuestion q = repository.findById(entry.getKey());
            if (q.getCorrectOption() == entry.getValue().charAt(0)) {
                score++;
            }
        }

        repository.saveResult("anonymous", score, total);

        return new QuizResultResponse(score, total);
    }


    public void addQuestion(QuizQuestion question) {
        repository.save(question);

    }
}
