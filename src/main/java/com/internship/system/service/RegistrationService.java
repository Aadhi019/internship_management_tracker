package com.internship.system.service;

import com.internship.system.entity.User;
import com.internship.system.entity.Student;
import com.internship.system.entity.Mentor;
import com.internship.system.repository.UserRepository;
import com.internship.system.repository.StudentRepository;
import com.internship.system.repository.MentorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class RegistrationService {
    
    private static final Logger logger = LoggerFactory.getLogger(RegistrationService.class);

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private MentorRepository mentorRepository;

    public Student registerStudent(String username, String password, String name, String email, String skills) {
        logger.info("Registering student: username={}, name={}, email={}", username, name, email);
        
        if (userRepository.findByUsername(username) != null) {
            logger.warn("Username already exists: {}", username);
            throw new RuntimeException("Username already exists");
        }
        
        User user = new User(null, username, password, "STUDENT");
        user = userRepository.save(user);
        logger.info("User created with ID: {}", user.getId());
        
        Student student = new Student(null, name, email, skills);
        student = studentRepository.save(student);
        logger.info("Student created with ID: {}", student.getId());
        
        return student;
    }

    public Mentor registerMentor(String username, String password, String name, String email, String expertise) {
        logger.info("Registering mentor: username={}, name={}, email={}", username, name, email);
        
        if (userRepository.findByUsername(username) != null) {
            logger.warn("Username already exists: {}", username);
            throw new RuntimeException("Username already exists");
        }
        
        User user = new User(null, username, password, "MENTOR");
        user = userRepository.save(user);
        logger.info("User created with ID: {}", user.getId());
        
        Mentor mentor = new Mentor(null, name, email, expertise);
        mentor = mentorRepository.save(mentor);
        logger.info("Mentor created with ID: {}", mentor.getId());
        
        return mentor;
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}