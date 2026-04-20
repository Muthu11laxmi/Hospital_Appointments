package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ REGISTER
    public User register(User user) {

        userRepository.findByEmail(user.getEmail())
                .ifPresent(u -> {
                    throw new RuntimeException("Email already registered");
                });

        if (user.getRole() == null) {
            user.setRole(User.Role.PATIENT);
        }

        return userRepository.save(user);
    }

    // ✅ LOGIN (FIXED)
    public User login(String email, String password)
    {
    	System.out.println("EMAIL FROM FRONTEND: " + email);
        System.out.println("PASSWORD FROM FRONTEND: " + password);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        System.out.println("PASSWORD IN DB: " + user.getPassword());

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return user; // ✅ VERY IMPORTANT
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getByRole(String role) {
        return userRepository.findByRole(User.Role.valueOf(role));
    }
}