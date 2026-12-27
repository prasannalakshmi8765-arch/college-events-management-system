
package com.example.collegeevents.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.collegeevents.entity.AppUser;
import com.example.collegeevents.repository.UserRepository;

@Service
public class RegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(AppUser user) {

        // Validate name
        if (user.getFullName() == null ||
                user.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Please enter your full name.");
        }

        // Validate email
        if (user.getEmail() == null ||
                user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Please enter your email address.");
        }

        String email = user.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "This email is already registered.");
        }

        // Validate password
        if (user.getPassword() == null ||
                user.getPassword().length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters.");
        }

        // Only Student and Organizer can register publicly
        String role = user.getRole();

        if (role == null ||
                (!role.equals("STUDENT") &&
                 !role.equals("ORGANIZER"))) {

            throw new IllegalArgumentException(
                    "Please select a valid account type.");
        }

        user.setFullName(user.getFullName().trim());
        user.setEmail(email);

        // Never store plain-text passwords
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        user.setRole(role);

        userRepository.save(user);
    }
}
