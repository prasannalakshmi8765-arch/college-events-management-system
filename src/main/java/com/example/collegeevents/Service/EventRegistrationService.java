package com.example.collegeevents.Service;



import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.collegeevents.entity.AppUser;
import com.example.collegeevents.entity.Event;
import com.example.collegeevents.entity.EventRegistration;
import com.example.collegeevents.repository.EventRegistrationRepository;
import com.example.collegeevents.repository.UserRepository;

@Service
public class EventRegistrationService {

    private final EventRegistrationRepository registrationRepository;
    private final UserRepository userRepository;
    private final EventService eventService;

    public EventRegistrationService(
            EventRegistrationRepository registrationRepository,
            UserRepository userRepository,
            EventService eventService) {

        this.registrationRepository = registrationRepository;
        this.userRepository = userRepository;
        this.eventService = eventService;
    }

    // Register student for an event
    @Transactional
    public void registerStudent(Long eventId, String email) {

        AppUser student = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalArgumentException("Student not found")
            );

        if (registrationRepository.existsByEvent_IdAndStudent_Id(
                eventId, student.getId())) {

            throw new IllegalArgumentException(
                "You have already registered for this event!"
            );
        }

        Event event = eventService.getEventById(eventId);

        EventRegistration registration = new EventRegistration();

        registration.setEvent(event);
        registration.setStudent(student);

        registrationRepository.save(registration);
    }

    // Get registrations of logged-in student
    public List<EventRegistration> getMyRegistrations(
            String email) {

        AppUser student = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalArgumentException("Student not found")
            );

        return registrationRepository.findByStudent_Id(
            student.getId()
        );
    }

    // Cancel registration
    @Transactional
    public void cancelRegistration(
            Long registrationId, String email) {

        AppUser student = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalArgumentException("Student not found")
            );

        EventRegistration registration =
            registrationRepository
                .findByIdAndStudent_Id(
                    registrationId, student.getId()
                )
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Registration not found"
                    )
                );

        registrationRepository.delete(registration);
    }
}
