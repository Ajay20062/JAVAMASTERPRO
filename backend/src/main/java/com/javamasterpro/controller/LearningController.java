package com.javamasterpro.controller;

import com.javamasterpro.dto.CourseDetailResponse;
import com.javamasterpro.dto.StudentProfileResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LearningController {

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {
        return Map.of(
                "modulesCompleted", 4,
                "remainingTopics", 18,
                "todayProgress", "3 hrs",
                "quizScore", "86%",
                "certificates", 1
        );
    }

    @GetMapping("/modules")
    public List<Map<String, String>> modules() {
        return List.of(
                Map.of("title", "Java Basics", "status", "In Progress"),
                Map.of("title", "OOP", "status", "Completed"),
                Map.of("title", "Collections", "status", "In Progress")
        );
    }

    @GetMapping("/quizzes")
    public List<Map<String, Object>> quizzes() {
        return List.of(
                Map.of("question", "What is JVM?", "answer", "Java Virtual Machine", "marks", 10),
                Map.of("question", "What is a constructor?", "answer", "A special method for object initialization", "marks", 10)
        );
    }

    @GetMapping("/courses/{id}")
    public CourseDetailResponse courseDetails(@PathVariable Long id) {
        return new CourseDetailResponse(
                id,
                "Java Full Stack Mastery",
                "A complete learning path for Java, Spring Boot, JDBC, and frontend essentials.",
                new String[]{"Java Basics", "OOP", "Collections", "Spring Boot"}
        );
    }

    @GetMapping("/profile/student")
    public StudentProfileResponse studentProfile() {
        return new StudentProfileResponse(
                "student",
                "student@javamasterpro.com",
                "STUDENT",
                "Full Stack Java"
        );
    }
}
