package com.javamasterpro.config;

import com.javamasterpro.model.ProgressRecord;
import com.javamasterpro.repository.ProgressRecordRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProgressSeeder {

    @Bean
    public CommandLineRunner seedProgress(ProgressRecordRepository repository) {
        return args -> {
            if (repository.findByUsername("student").isEmpty()) {
                ProgressRecord record = new ProgressRecord();
                record.setUsername("student");
                record.setModuleName("Java Basics");
                record.setCompletedTopics(4);
                record.setTotalTopics(6);
                record.setQuizScore(86);
                repository.save(record);
            }
        };
    }
}
