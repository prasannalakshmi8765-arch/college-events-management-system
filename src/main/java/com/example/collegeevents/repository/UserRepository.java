package com.example.collegeevents.repository;




import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.collegeevents.entity.AppUser;

public interface UserRepository
        extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByEmail(String email);

    boolean existsByEmail(String email);
}
