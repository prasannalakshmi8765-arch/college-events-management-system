package com.example.collegeevents.repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.collegeevents.entity.EventRegistration;

public interface EventRegistrationRepository
        extends JpaRepository<EventRegistration, Long> {

    boolean existsByEvent_IdAndStudent_Id(
        Long eventId, Long studentId
    );

    List<EventRegistration> findByStudent_Id(Long studentId);

    Optional<EventRegistration> findByIdAndStudent_Id(
        Long registrationId, Long studentId
    );

}
