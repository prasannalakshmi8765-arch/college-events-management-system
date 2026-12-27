package com.example.collegeevents.controller;




import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.collegeevents.Service.EventRegistrationService;
import com.example.collegeevents.Service.EventService;

@Controller
@RequestMapping("/student")
public class StudentRegistrationController {

    private final EventRegistrationService registrationService;
    private final EventService eventService;

    public StudentRegistrationController(
            EventRegistrationService registrationService,
            EventService eventService) {

        this.registrationService = registrationService;
        this.eventService = eventService;
    }

    // Display available events
    @GetMapping("/events")
    public String viewEvents(Model model) {

        model.addAttribute(
            "events",
            eventService.getAllEvents()
        );

        return "student-events";
    }

    // Register for an event
    @PostMapping("/register/{eventId}")
    public String registerEvent(
            @PathVariable Long eventId,
            Authentication authentication) {

        registrationService.registerStudent(
            eventId,
            authentication.getName()
        );

        return "redirect:/student/my-registrations?success";
    }

    // Display student's registrations
    @GetMapping("/my-registrations")
    public String myRegistrations(
            Authentication authentication,
            Model model) {

        model.addAttribute(
            "registrations",
            registrationService.getMyRegistrations(
                authentication.getName()
            )
        );

        return "my-registrations";
    }

    // Cancel registration
    @PostMapping("/cancel/{registrationId}")
    public String cancelRegistration(
            @PathVariable Long registrationId,
            Authentication authentication) {

        registrationService.cancelRegistration(
            registrationId,
            authentication.getName()
        );

        return "redirect:/student/my-registrations?cancelled";
 
    }
}
