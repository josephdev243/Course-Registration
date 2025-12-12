package com.university.courseregistration.repository;

import com.university.courseregistration.model.Registration;
import com.university.courseregistration.model.Student;
import com.university.courseregistration.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    List<Registration> findByStudentId(Long studentId);
    Optional<Registration> findByStudentAndCourse(Student student, Course course);
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}
