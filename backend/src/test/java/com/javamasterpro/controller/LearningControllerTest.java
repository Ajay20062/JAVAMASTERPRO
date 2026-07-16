package com.javamasterpro.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LearningController.class)
class LearningControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void dashboardShouldReturnExpectedSummary() throws Exception {
        mockMvc.perform(get("/api/dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.modulesCompleted").value(4))
                .andExpect(jsonPath("$.remainingTopics").value(18))
                .andExpect(jsonPath("$.quizScore").value("86%"));
    }

    @Test
    void modulesShouldReturnListOfModules() throws Exception {
        mockMvc.perform(get("/api/modules"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].title").value("Java Basics"));
    }

    @Test
    void courseDetailsShouldReturnCourseMetadata() throws Exception {
        mockMvc.perform(get("/api/courses/42"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(42))
                .andExpect(jsonPath("$.title").value("Java Full Stack Mastery"));
    }

    @Test
    void studentProfileShouldReturnStudentDetails() throws Exception {
        mockMvc.perform(get("/api/profile/student"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("student"))
                .andExpect(jsonPath("$.role").value("STUDENT"));
    }
}
