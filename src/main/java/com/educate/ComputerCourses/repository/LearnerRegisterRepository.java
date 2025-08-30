package com.educate.ComputerCourses.repository;

import com.educate.ComputerCourses.model.LearnerRegistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LearnerRegisterRepository extends JpaRepository<LearnerRegistry,Integer> {
}
