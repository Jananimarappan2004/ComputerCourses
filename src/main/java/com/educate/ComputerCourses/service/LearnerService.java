package com.educate.ComputerCourses.service;

import com.educate.ComputerCourses.model.LearnerRegistry;
import com.educate.ComputerCourses.repository.LearnerRegisterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LearnerService {
    @Autowired
    LearnerRegisterRepository learnerRegisterRepository;
    public void registerLearner
            (String age, String category, String email, String gender, String mobile, String name) {
        LearnerRegistry studentRegistry = new LearnerRegistry(age ,category,email,gender, mobile, name);
        learnerRegisterRepository.save(studentRegistry);
    }

    public List<LearnerRegistry> getVisitedStudentsList() {
        return learnerRegisterRepository.findAll();
    }

}
