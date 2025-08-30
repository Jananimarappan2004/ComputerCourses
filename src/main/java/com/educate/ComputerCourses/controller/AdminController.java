package com.educate.ComputerCourses.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {
    @GetMapping("/enrolledlearners")
    public String showEnrolledLearners() {
        return "enrolledlearners"; // corresponds to enrolledlearners.html
    }

    @GetMapping("/availablecourses")
    public String showAvailableCourses() {
        return "availablecourses";
    }

    @GetMapping("/addcourse")
    public String showAddCoursePage() {
        return "addcourse";
    }

    @GetMapping("/enrolledlist")
    public String showEnrolledList() {
        return "enrolledlist";
    }
}
