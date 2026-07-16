package com.javamasterpro.config;

import com.javamasterpro.model.Course;
import com.javamasterpro.model.Module;
import com.javamasterpro.model.Topic;
import com.javamasterpro.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CourseSeeder {

    @Bean
    public CommandLineRunner seedCourses(CourseRepository courseRepository) {
        return args -> {
            if (courseRepository.count() == 0) {
                Course course = new Course();
                course.setTitle("Java Full Stack Mastery");
                course.setDescription("Core Java, OOP, JDBC, Hibernate, Spring Boot, and frontend concepts.");

                Module basics = new Module();
                basics.setTitle("Java Basics");
                basics.setDescription("Learn variables, operators, loops, and control statements.");
                basics.setCourse(course);

                Topic variables = new Topic();
                variables.setTitle("Variables and Data Types");
                variables.setContent("Java supports primitive types like int, double, boolean, and reference types like String.");
                variables.setModule(basics);

                Topic oop = new Topic();
                oop.setTitle("Object Oriented Programming");
                oop.setContent("OOP introduces classes, objects, inheritance, abstraction, polymorphism, and encapsulation.");
                oop.setModule(basics);

                basics.setTopics(java.util.List.of(variables, oop));
                course.setModules(java.util.List.of(basics));
                courseRepository.save(course);
            }
        };
    }
}
