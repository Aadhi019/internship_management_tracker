package com.internship.system.service;

import com.internship.system.entity.User;
import com.internship.system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User authenticateUser(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public boolean hasPermission(User user, String permission) {
        if (user.getRole().equals("ADMIN")) return true;
        if (user.getRole().equals("MENTOR") && (permission.equals("VIEW_STUDENTS") || permission.equals("EVALUATE"))) return true;
        if (user.getRole().equals("STUDENT") && permission.equals("SUBMIT")) return true;
        return false;
    }
}
