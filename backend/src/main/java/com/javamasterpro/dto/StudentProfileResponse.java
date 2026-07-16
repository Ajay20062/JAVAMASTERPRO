package com.javamasterpro.dto;

public class StudentProfileResponse {
    private String username;
    private String email;
    private String role;
    private String track;

    public StudentProfileResponse(String username, String email, String role, String track) {
        this.username = username;
        this.email = email;
        this.role = role;
        this.track = track;
    }

    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getTrack() { return track; }
}
