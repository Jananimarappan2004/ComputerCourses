package com.educate.ComputerCourses.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class DashboardController {
    @GetMapping("/admin/dashboard")
    public String showAdminDashboard() {
        return "admindashboard"; // loads admindashboard.html from templates
    }

    @GetMapping("/user/home")
    public String showUserDashboard() {
        return "userdashboard"; // loads userdashboard.html from templates
    }
}
