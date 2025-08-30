package com.educate.ComputerCourses.service;

import com.educate.ComputerCourses.model.Course;
import com.educate.ComputerCourses.model.CourseRegistry;
import com.educate.ComputerCourses.repository.CourseRegistryRepository;
import com.educate.ComputerCourses.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public List<Course> getCourseById(String courseId) {
        return Collections.singletonList(courseRepository.findById(courseId).
                orElse(new Course
                        ("0", "Nil", 0, "Nil")));
    }

    public void addCourse(Course course) {
        courseRepository.save(course);
    }


    @Autowired
    CourseRegistryRepository courseRegistryRepository;
    public List<CourseRegistry> getEnrolledStudentsList() {
        return courseRegistryRepository.findAll();
    }

    public void registerCourse(String courseEnrolled,String courseId, String email, String name) {
        CourseRegistry courseRegistry = new CourseRegistry(courseEnrolled, courseId,email, name);
        courseRegistryRepository.save(courseRegistry);
    }
}
