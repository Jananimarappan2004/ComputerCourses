package com.educate.ComputerCourses.repository;

import com.educate.ComputerCourses.model.CourseRegistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRegistryRepository extends JpaRepository<CourseRegistry, Integer> {
    List<CourseRegistry> findByEmail(String email);
}
