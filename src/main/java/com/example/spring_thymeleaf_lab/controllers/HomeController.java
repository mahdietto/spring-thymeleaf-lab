package com.example.spring_thymeleaf_lab.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")  // Handles GET requests to "/"
    public String home(Model model) {
        // Pass a message to the view
        model.addAttribute("message", "Welcome to Spring MVC with Thymeleaf!");
        // Return the view name (home.html)
        return "home";
    }
}