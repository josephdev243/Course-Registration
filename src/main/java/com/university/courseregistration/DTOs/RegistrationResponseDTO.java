package com.university.courseregistration.DTOs;

import java.time.LocalDateTime;

public class RegistrationResponseDTO {
    private Long id;
    private LocalDateTime registrationDate;
    private CourseDTO course;

    // Constructors
    public RegistrationResponseDTO() {}

    public RegistrationResponseDTO(Long id, LocalDateTime registrationDate, CourseDTO course) {
        this.id = id;
        this.registrationDate = registrationDate;
        this.course = course;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public CourseDTO getCourse() {
        return course;
    }

    public void setCourse(CourseDTO course) {
        this.course = course;
    }
}