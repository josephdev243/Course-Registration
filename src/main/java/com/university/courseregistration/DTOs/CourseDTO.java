package com.university.courseregistration.DTOs;

public class CourseDTO {
    private Long id;
    private String code;
    private String title;
    private String description;
    private Integer credits;
    private Integer capacity;
    private Integer enrolled;
    private Integer availableSeats;

    // Constructors
    public CourseDTO() {}

    public CourseDTO(Long id, String code, String title, String description,
                     Integer credits, Integer capacity, Integer enrolled) {
        this.id = id;
        this.code = code;
        this.title = title;
        this.description = description;
        this.credits = credits;
        this.capacity = capacity;
        this.enrolled = enrolled;
        this.availableSeats = capacity - enrolled;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
        // Recalculate available seats when capacity changes
        if (this.enrolled != null) {
            this.availableSeats = capacity - this.enrolled;
        }
    }

    public Integer getEnrolled() {
        return enrolled;
    }

    public void setEnrolled(Integer enrolled) {
        this.enrolled = enrolled;
        // Recalculate available seats when enrolled changes
        if (this.capacity != null) {
            this.availableSeats = this.capacity - enrolled;
        }
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }
}