
package com.example.collegeevents.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.collegeevents.entity.AppUser;
import com.example.collegeevents.user.RegistrationService;

@Controller
public class AuthController {

    private final RegistrationService registrationService;

    public AuthController(
            RegistrationService registrationService) {

        this.registrationService = registrationService;
    }

    // Login page
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Access denied page
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }

    // Show registration page
    @GetMapping("/register")
    public String showRegistration(
            Model model,
            @RequestParam(name = "role", required = false)
            String role) {

        AppUser user = new AppUser();

        if ("ORGANIZER".equals(role)) {
            user.setRole("ORGANIZER");
        } else {
            user.setRole("STUDENT");
        }

        model.addAttribute("user", user);

        return "register";
    }

    // Process registration
    @PostMapping("/register")
    public String register(
            @ModelAttribute("user") AppUser user,
            Model model) {

        try {

            registrationService.registerUser(user);

            return "redirect:/login?registered=true";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());

            return "register";
        }
    }
}
