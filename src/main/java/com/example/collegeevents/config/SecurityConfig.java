
package com.example.collegeevents.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Password encryption
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Application security configuration
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http

            // URL access permissions
            .authorizeHttpRequests(auth -> auth

                // Public pages: no login required
                .requestMatchers(
                    "/",
                    "/login",
                    "/register",
                    "/access-denied",
                    "/error",
                    "/css/**",
                    "/js/**",
                    "/images/**"
                ).permitAll()

                // Admin can access everything under /admin
                .requestMatchers("/admin/**")
                    .hasRole("ADMIN")

                // Organizer dashboard
                .requestMatchers("/organizer/**")
                    .hasAnyRole("ORGANIZER", "ADMIN")

                // Student dashboard
                .requestMatchers("/student/**")
                    .hasAnyRole("STUDENT", "ADMIN")

                // Add new events: Organizer and Admin
                .requestMatchers(
                    "/events/new",
                    "/events/save"
                ).hasAnyRole("ORGANIZER", "ADMIN")

                // Edit and delete events: Admin only
                .requestMatchers(
                    "/events/edit/**",
                    "/events/delete/**"
                ).hasRole("ADMIN")

                // View all events and categories:
                // Students, Organizers, Admin and public visitors
                .requestMatchers(
                    "/events",
                    "/events/**"
                ).permitAll()

                // All other pages require login
                .anyRequest().authenticated()
            )

            // Login configuration
            .formLogin(form -> form

                .loginPage("/login")

                .successHandler((request, response, authentication) -> {

                    String selectedRole = request.getParameter("role");

                    // Check selected role against database role
                    boolean roleMatches =
                        selectedRole != null &&
                        authentication.getAuthorities()
                            .stream()
                            .anyMatch(authority ->
                                authority.getAuthority()
                                    .equals("ROLE_" + selectedRole)
                            );

                    // Reject incorrect role selection
                    if (!roleMatches) {

                        org.springframework.security.core.context
                            .SecurityContextHolder.clearContext();

                        jakarta.servlet.http.HttpSession session =
                            request.getSession(false);

                        if (session != null) {
                            session.invalidate();
                        }

                        response.sendRedirect(
                            "/login?roleError=true"
                        );

                        return;
                    }

                    // Redirect to the correct dashboard
                    if ("ADMIN".equals(selectedRole)) {

                        response.sendRedirect(
                            "/admin/dashboard"
                        );

                    } else if ("ORGANIZER".equals(selectedRole)) {

                        response.sendRedirect(
                            "/organizer/dashboard"
                        );

                    } else if ("STUDENT".equals(selectedRole)) {

                        response.sendRedirect(
                            "/student/dashboard"
                        );
                    }
                })

                .failureUrl("/login?error=true")

                .permitAll()
            )

            // Logout configuration
            .logout(logout -> logout

                .logoutUrl("/logout")

                .logoutSuccessUrl("/?logout=true")

                .invalidateHttpSession(true)

                .clearAuthentication(true)

                .permitAll()
            )

            // Access denied page
            .exceptionHandling(exception -> exception

                .accessDeniedPage("/access-denied")
            );

        return http.build();
    }
}
