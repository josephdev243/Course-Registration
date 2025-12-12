package com.university.courseregistration.Mappers;

import com.university.courseregistration.DTOs.RegistrationResponseDTO;
import com.university.courseregistration.model.Registration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class RegistrationMapper {

    @Autowired
    private CourseMapper courseMapper;

    public RegistrationResponseDTO toResponseDTO(Registration registration) {
        if (registration == null) return null;

        RegistrationResponseDTO dto = new RegistrationResponseDTO();
        dto.setId(registration.getId());
        dto.setRegistrationDate(registration.getRegistrationDate());  // Direct assignment works now

        // Only include course, not course.registrations
        if (registration.getCourse() != null) {
            dto.setCourse(courseMapper.toDTO(registration.getCourse()));
        }

        return dto;
    }

    public Registration toEntity(RegistrationRequestDTO dto) {
        if (dto == null) return null;

        Registration registration = new Registration();
        registration.setRegistrationDate(LocalDateTime.now());  // Use LocalDateTime.now()

        // Student and Course will be set by IDs in service
        return registration;
    }
}