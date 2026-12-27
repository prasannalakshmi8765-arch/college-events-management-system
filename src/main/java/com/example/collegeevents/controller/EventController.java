
package com.example.collegeevents.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.collegeevents.entity.Event;
import com.example.collegeevents.Service.EventService;
import com.example.collegeevents.repository.EventRepository;

@Controller
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;
    private final EventRepository eventRepository;

    public EventController(
            EventService eventService,
            EventRepository eventRepository) {

        this.eventService = eventService;
        this.eventRepository = eventRepository;
    }

    // Display all events
    @GetMapping
    public String listEvents(Model model) {

        model.addAttribute(
                "events",
                eventService.getAllEvents()
        );

        model.addAttribute("pageTitle", "All College Events");

        return "events";
    }

    // Display events by category
    @GetMapping("/category/{category}")
    public String listEventsByCategory(
            @PathVariable String category,
            Model model) {

        if (!category.equalsIgnoreCase("Technical")
                && !category.equalsIgnoreCase("Cultural")
                && !category.equalsIgnoreCase("Academic")) {

            return "redirect:/events";
        }

        model.addAttribute(
                "events",
                eventRepository.findByCategoryIgnoreCase(category)
        );

        model.addAttribute(
                "pageTitle",
                category + " Events"
        );

        model.addAttribute("selectedCategory", category);

        return "events";
    }

    // Display add event form
    @GetMapping("/new")
    public String showAddForm(Model model) {

        model.addAttribute("event", new Event());

        return "event-form";
    }

    // Save new event or update existing event
    @PostMapping("/save")
    public String saveEvent(@ModelAttribute Event event) {

        eventService.saveEvent(event);

        return "redirect:/events";
    }

    // Display edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "event",
                eventService.getEventById(id)
        );

        return "event-form";
    }

    // Delete event
    @PostMapping("/delete/{id}")
    public String deleteEvent(@PathVariable Long id) {

        eventService.deleteEvent(id);

        return "redirect:/events";
    }
}
