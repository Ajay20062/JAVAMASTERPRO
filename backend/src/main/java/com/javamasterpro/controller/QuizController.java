package com.javamasterpro.controller;

import com.javamasterpro.model.QuizResult;
import com.javamasterpro.repository.QuizResultRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class QuizController {
    private final QuizResultRepository quizResultRepository;

    public QuizController(QuizResultRepository quizResultRepository) {
        this.quizResultRepository = quizResultRepository;
    }

    @GetMapping("/quiz-results/{username}")
    public List<QuizResult> getQuizResults(@PathVariable String username) {
        return quizResultRepository.findByUsername(username);
    }

    @PostMapping("/quiz-results")
    public ResponseEntity<?> saveQuizResult(@RequestBody QuizResult quizResult) {
        quizResultRepository.save(quizResult);
        return ResponseEntity.ok(Map.of("message", "Quiz result saved"));
    }
}
