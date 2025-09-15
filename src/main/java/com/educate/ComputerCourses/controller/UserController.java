package com.educate.ComputerCourses.controller;

import com.educate.ComputerCourses.model.Users;
import com.educate.ComputerCourses.repository.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    @GetMapping("/registerCourse")
    public String registerCourse() {
        return "register"; // corresponds to register.html
    }
    @GetMapping("/user/enrolled")
    public String showEnrolledPage() {
        return "individualcourses"; // loads individualcourses.html
    }


}
