package com.university.courseregistration.repository;

import com.university.courseregistration.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByCapacityGreaterThan(Integer capacity);

    // Add this method for better course lookup
    Optional<Course> findByCode(String code);
}