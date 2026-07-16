package com.javamasterpro.controller;

import com.javamasterpro.model.Course;
import com.javamasterpro.model.Module;
import com.javamasterpro.model.Topic;
import com.javamasterpro.repository.CourseRepository;
import com.javamasterpro.repository.ModuleRepository;
import com.javamasterpro.repository.TopicRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final CourseRepository courseRepository;
    private final ModuleRepository moduleRepository;
    private final TopicRepository topicRepository;

    public AdminController(CourseRepository courseRepository, ModuleRepository moduleRepository, TopicRepository topicRepository) {
        this.courseRepository = courseRepository;
        this.moduleRepository = moduleRepository;
        this.topicRepository = topicRepository;
    }

    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courseRepository.findAll();
    }

    @PostMapping("/courses")
    public ResponseEntity<?> createCourse(@RequestBody Map<String, String> payload) {
        Course course = new Course();
        course.setTitle(payload.get("title"));
        course.setDescription(payload.get("description"));
        courseRepository.save(course);
        return ResponseEntity.ok(Map.of("message", "Course created"));
    }

    @PostMapping("/modules")
    public ResponseEntity<?> createModule(@RequestBody Map<String, Object> payload) {
        Course course = courseRepository.findById(Long.valueOf(payload.get("courseId").toString())).orElseThrow();
        Module module = new Module();
        module.setTitle(payload.get("title").toString());
        module.setDescription(payload.get("description").toString());
        module.setCourse(course);
        moduleRepository.save(module);
        return ResponseEntity.ok(Map.of("message", "Module created"));
    }

    @PostMapping("/topics")
    public ResponseEntity<?> createTopic(@RequestBody Map<String, Object> payload) {
        Module module = moduleRepository.findById(Long.valueOf(payload.get("moduleId").toString())).orElseThrow();
        Topic topic = new Topic();
        topic.setTitle(payload.get("title").toString());
        topic.setContent(payload.get("content").toString());
        topic.setModule(module);
        topicRepository.save(topic);
        return ResponseEntity.ok(Map.of("message", "Topic created"));
    }
}
