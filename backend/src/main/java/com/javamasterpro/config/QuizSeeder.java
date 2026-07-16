package com.javamasterpro.config;

import com.javamasterpro.model.QuizResult;
import com.javamasterpro.repository.QuizResultRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuizSeeder {

    @Bean
    public CommandLineRunner seedQuizResults(QuizResultRepository repository) {
        return args -> {
            if (repository.findByUsername("student").isEmpty()) {
                QuizResult result = new QuizResult();
                result.setUsername("student");
                result.setQuizName("Java Basics Quiz");
                result.setScore(8);
                result.setTotalQuestions(10);
                repository.save(result);
            }
        };
    }
}
