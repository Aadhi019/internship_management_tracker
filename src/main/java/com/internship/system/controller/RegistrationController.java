package com.internship.system.controller;

import com.internship.system.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/register")
@CrossOrigin(origins = "*")
public class RegistrationController {
    
    private static final Logger logger = LoggerFactory.getLogger(RegistrationController.class);

    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/student")
    public ResponseEntity<String> registerStudent(@RequestParam String username,
                                                @RequestParam String password,
                                                @RequestParam String name,
                                                @RequestParam String email,
                                                @RequestParam String skills) {
        logger.info("Student registration request: username={}", username);
        try {
            registrationService.registerStudent(username, password, name, email, skills);
            logger.info("Student registration successful: username={}", username);
            return ResponseEntity.ok("Registration successful");
        } catch (RuntimeException e) {
            logger.error("Student registration failed: username={}, error={}", username, e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during student registration: username={}", username, e);
            return ResponseEntity.badRequest().body("Registration failed");
        }
    }

    @PostMapping("/mentor")
    public ResponseEntity<String> registerMentor(@RequestParam String username,
                                               @RequestParam String password,
                                               @RequestParam String name,
                                               @RequestParam String email,
                                               @RequestParam String expertise) {
        logger.info("Mentor registration request: username={}", username);
        try {
            registrationService.registerMentor(username, password, name, email, expertise);
            logger.info("Mentor registration successful: username={}", username);
            return ResponseEntity.ok("Registration successful");
        } catch (RuntimeException e) {
            logger.error("Mentor registration failed: username={}, error={}", username, e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during mentor registration: username={}", username, e);
            return ResponseEntity.badRequest().body("Registration failed");
        }
    }
}