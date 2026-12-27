package com.example.collegeevents.Service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.example.collegeevents.entity.Event;
import com.example.collegeevents.repository.EventRepository;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // Create or update event
    public Event saveEvent(Event event) {
        return eventRepository.save(event);
    }

    // Display all events
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Find event by ID
    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Event not found with ID: " + id
                    )
                );
    }

    // Delete event
    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}
