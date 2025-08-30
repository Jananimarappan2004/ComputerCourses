package com.educate.ComputerCourses.controller;

import com.educate.ComputerCourses.model.Users;
import com.educate.ComputerCourses.repository.UserDetailsRepository;
import com.educate.ComputerCourses.service.LearnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PublicController {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    UserDetailsRepository userDetailsRepository;
    @GetMapping("/public/mainPage")
    public String showMainPage(){
        return "mainindex";
    }
    @GetMapping("/public/signIn")
    public String getsignIn(){
        return "login";
    }
    @GetMapping("/public/signUp")
    public String getSignUp(){
        return "learnerRegister";
    }
    @Autowired
    LearnerService learnerService;
    @PostMapping("/public/courses/log_in")
    public String login(@RequestParam("age") String age,
                        @RequestParam("category") String category,
                        @RequestParam("email") String email,
                        @RequestParam("gender") String gender,
                        @RequestParam("mobile") String mobile,
                        @RequestParam("name") String name
    ){
        learnerService.registerLearner(age,category,email,gender,mobile,name);
        return "redirect:/public/confirmSignIn";
    }
    @GetMapping("/public/confirmSignIn")
    public String showSignIn(){
        return "confirmSignIn";
    }
    @PostMapping("/public/courses/save_user")
    public String saveUser(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String roll) {
        Users user = new Users();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRoll(roll);
        userDetailsRepository.save(user);

        return "redirect:/login";
    }
}
