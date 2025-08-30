package com.educate.ComputerCourses.service;

import com.educate.ComputerCourses.model.CourseRegistry;
import com.educate.ComputerCourses.repository.CourseRegistryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseRegistryService {
    @Autowired
    CourseRegistryRepository courseRegistryRepository;

    public List<CourseRegistry> getCourseEnrolledByEmail(String email) {
        return courseRegistryRepository.findByEmail(email);
    }
}
