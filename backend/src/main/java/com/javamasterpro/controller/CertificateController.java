package com.javamasterpro.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class CertificateController {

    @GetMapping("/certificate/{username}")
    public ResponseEntity<?> generateCertificate(@PathVariable String username) {
        return ResponseEntity.ok(Map.of(
                "username", username,
                "message", "Certificate generated successfully",
                "course", "Java Full Stack Mastery"
        ));
    }
}
