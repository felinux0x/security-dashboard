package com.example.securitydashboard.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard"; // Refers to dashboard.html Thymeleaf template
    }

    @GetMapping("/admin")
    public String admin() {
        return "admin"; // Refers to admin.html Thymeleaf template
    }
}
