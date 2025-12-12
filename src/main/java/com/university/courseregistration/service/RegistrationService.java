package com.university.courseregistration.service;

import com.university.courseregistration.model.Registration;
import com.university.courseregistration.model.Student;
import com.university.courseregistration.model.Course;
import com.university.courseregistration.repository.RegistrationRepository;
import com.university.courseregistration.repository.StudentRepository;
import com.university.courseregistration.repository.CourseRepository;
import com.university.courseregistration.exception.DuplicateRegistrationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public List<Registration> getRegistrationsByStudent(Long studentId) {
        return registrationRepository.findByStudentId(studentId);
    }

    @Transactional
    public Registration registerCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // Check for duplicate registration
        if (registrationRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new DuplicateRegistrationException("You are already registered for this course");
        }

        // Check course capacity
        if (course.getEnrolled() >= course.getCapacity()) {
            throw new IllegalStateException("Course is full");
        }

        // Create registration
        Registration registration = new Registration(student, course);
        registration = registrationRepository.save(registration);

        // Update enrolled count
        course.setEnrolled(course.getEnrolled() + 1);
        courseRepository.save(course);

        return registration;
    }

    @Transactional
    public void dropCourse(Long registrationId) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new RuntimeException("Registration not found"));

        Course course = registration.getCourse();

        // Update enrolled count
        course.setEnrolled(course.getEnrolled() - 1);
        courseRepository.save(course);

        // Delete registration
        registrationRepository.delete(registration);
    }
}