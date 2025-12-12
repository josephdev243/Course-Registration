package com.university.courseregistration.dto;

import com.university.courseregistration.DTOs.RegistrationResponseDTO;

import java.util.List;

public class StudentDTO {
    private Long id;
    private String name;
    private String email;
    private List<RegistrationResponseDTO> registrations;

    // Constructors
    public StudentDTO() {}

    public StudentDTO(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<RegistrationResponseDTO> getRegistrations() { return registrations; }
    public void setRegistrations(List<RegistrationResponseDTO> registrations) {
        this.registrations = registrations;
    }
}