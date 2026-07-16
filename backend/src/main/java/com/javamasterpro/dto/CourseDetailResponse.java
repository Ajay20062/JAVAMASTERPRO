package com.javamasterpro.dto;

public class CourseDetailResponse {
    private Long id;
    private String title;
    private String description;
    private String[] modules;

    public CourseDetailResponse(Long id, String title, String description, String[] modules) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.modules = modules;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String[] getModules() { return modules; }
}
