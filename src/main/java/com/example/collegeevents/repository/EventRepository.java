
package com.example.collegeevents.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.collegeevents.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {

    // Find events belonging to a selected category
    List<Event> findByCategoryIgnoreCase(String category);

}
