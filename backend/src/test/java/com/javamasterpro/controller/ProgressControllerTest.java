package com.javamasterpro.controller;

import com.javamasterpro.model.ProgressRecord;
import com.javamasterpro.repository.ProgressRecordRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProgressController.class)
class ProgressControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProgressRecordRepository progressRecordRepository;

    @Test
    void getProgressShouldReturnRepositoryResults() throws Exception {
        ProgressRecord record = new ProgressRecord();
        record.setUsername("student");
        when(progressRecordRepository.findByUsername("student")).thenReturn(List.of(record));

        mockMvc.perform(get("/api/progress/student"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value("student"));
    }

    @Test
    void saveProgressShouldPersistAndReturnConfirmation() throws Exception {
        mockMvc.perform(post("/api/progress")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"student\",\"moduleName\":\"Java Basics\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Progress updated"));

        verify(progressRecordRepository).save(any(ProgressRecord.class));
    }
}
