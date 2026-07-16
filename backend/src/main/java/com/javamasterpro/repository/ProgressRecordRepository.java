package com.javamasterpro.repository;

import com.javamasterpro.model.ProgressRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgressRecordRepository extends JpaRepository<ProgressRecord, Long> {
    List<ProgressRecord> findByUsername(String username);
}
