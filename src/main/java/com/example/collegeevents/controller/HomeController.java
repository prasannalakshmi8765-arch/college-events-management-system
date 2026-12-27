
package com.example.collegeevents.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.collegeevents.Service.EventService;

@Controller
public class HomeController {

    private final EventService eventService;

    public HomeController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute(
                "collegeName",
                "NNRG College"
        );

        model.addAttribute(
                "message",
                "Welcome to College Events & Activities Management System"
        );

        model.addAttribute(
                "events",
                eventService.getAllEvents()
        );

        return "index";
    }
}
