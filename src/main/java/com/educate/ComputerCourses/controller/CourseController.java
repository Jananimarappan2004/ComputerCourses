package com.educate.ComputerCourses.controller;

import com.educate.ComputerCourses.model.Course;
import com.educate.ComputerCourses.model.CourseRegistry;
import com.educate.ComputerCourses.model.LearnerRegistry;
import com.educate.ComputerCourses.model.Users;
import com.educate.ComputerCourses.service.CourseRegistryService;
import com.educate.ComputerCourses.service.CourseService;
import com.educate.ComputerCourses.service.LearnerService;
import com.educate.ComputerCourses.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@CrossOrigin(origins = {"http://127.0.0.1:5500"})
public class CourseController {
    @Autowired
    UserService userService;
    @Autowired
     CourseService courseService;
    @Autowired
    LearnerService learnerService;
    @Autowired
    CourseRegistryService courseRegistryService;
    @GetMapping("/courses") // this is for available courses // System.out
    public List<Course> getAllCourses(){
        return courseService.getAllCourses();
    }
    @GetMapping("/courses/{courseId}")
    public List<Course> getCourseById(@PathVariable String courseId){
      return courseService.getCourseById(courseId);
    }
    @GetMapping("/user/courseEnrolled/{email}")
    public List<CourseRegistry> getCourseRegistryByEmail(@PathVariable String email){
        return courseRegistryService.getCourseEnrolledByEmail(email);
    }
    @PostMapping("/registerCourse")
    public String registerCourse(@RequestParam("courseEnrolled") String courseEnrolled,
                                 @RequestParam("courseId") String courseId,
                                 @RequestParam("email") String email,
                                 @RequestParam("name") String name){
        courseService.registerCourse(courseEnrolled, courseId, email, name);
        return "Congrats !!! "+name+" for successfully enrolled into the course "+courseEnrolled;
    }
    @PostMapping("/admin/addCourses") // System.in
    public String addCourse(@RequestBody Course course){
        courseService.addCourse(course);
        return "Course added successfully";
    }
    @GetMapping("/admin/courses/studentsEnrolled")//get enrolled students List
    public List<CourseRegistry> getEnrolledStudentsList(){
        return courseService.getEnrolledStudentsList();
    }
    @PostMapping("/admin/addUser") // add the users
    public Users addUser(@RequestBody Users user){
        return userService.addUser(user);
    }
    @GetMapping("/admin/courses/log_in")//get enrolled students List
    public List<LearnerRegistry> getEnrolledLearnerList(){
        return learnerService.getVisitedStudentsList();
    }
}
