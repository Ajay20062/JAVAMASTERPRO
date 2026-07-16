package com.javamasterpro.controller;

import com.javamasterpro.model.ProgressRecord;
import com.javamasterpro.repository.ProgressRecordRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProgressController {
    private final ProgressRecordRepository progressRecordRepository;

    public ProgressController(ProgressRecordRepository progressRecordRepository) {
        this.progressRecordRepository = progressRecordRepository;
    }

    @GetMapping("/progress/{username}")
    public List<ProgressRecord> getProgress(@PathVariable String username) {
        return progressRecordRepository.findByUsername(username);
    }

    @PostMapping("/progress")
    public ResponseEntity<?> saveProgress(@RequestBody ProgressRecord progressRecord) {
        progressRecordRepository.save(progressRecord);
        return ResponseEntity.ok(Map.of("message", "Progress updated"));
    }
}
