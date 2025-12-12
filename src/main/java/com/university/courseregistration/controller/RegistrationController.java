package com.university.courseregistration.controller;

import com.university.courseregistration.DTOs.RegistrationRequest;
import com.university.courseregistration.model.Registration;
import com.university.courseregistration.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/register")
    public ResponseEntity<?> registerCourse(@RequestBody RegistrationRequest request) {
        try {
            Registration registration = registrationService.registerCourse(
                    request.getStudentId(),
                    request.getCourseId()
            );
            return ResponseEntity.ok(registration);
        } catch (Exception e) {
            // Return specific error messages for business logic failures
            String errorMessage = e.getMessage();
            if (errorMessage.contains("already registered")) {
                return ResponseEntity.badRequest().body("You are already registered for this course");
            } else if (errorMessage.contains("Course is full")) {
                return ResponseEntity.badRequest().body("Course is full");
            } else if (errorMessage.contains("not found")) {
                return ResponseEntity.badRequest().body(errorMessage);
            }
            return ResponseEntity.badRequest().body("Registration failed: " + errorMessage);
        }
    }

    @DeleteMapping("/drop/{id}")
    public ResponseEntity<String> dropCourse(@PathVariable Long id) {
        try {
            registrationService.dropCourse(id);
            return ResponseEntity.ok("Course dropped successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error dropping course: " + e.getMessage());
        }
    }

    @GetMapping("/registrations")
    public ResponseEntity<List<Registration>> getStudentRegistrations(@RequestParam Long studentId) {
        List<Registration> registrations = registrationService.getRegistrationsByStudent(studentId);
        return ResponseEntity.ok(registrations);
    }
}