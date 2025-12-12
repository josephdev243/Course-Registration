package com.university.courseregistration.Mappers;

import com.university.courseregistration.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class StudentMapper {

    @Autowired
    private RegistrationMapper registrationMapper;

    public com.university.courseregistration.dto.StudentDTO toDTO(Student student) {
        if (student == null) return null;

        com.university.courseregistration.dto.StudentDTO dto = new com.university.courseregistration.dto.StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());

        // Convert registrations if needed
        if (student.getRegistrations() != null) {
            dto.setRegistrations(
                    student.getRegistrations().stream()
                            .map(registrationMapper::toResponseDTO)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    public Student toEntity(com.university.courseregistration.dto.StudentDTO dto) {
        if (dto == null) return null;

        Student student = new Student();
        student.setId(dto.getId());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        return student;
    }
}