package com.myJiraApplicarion.javaAPI.Jira.controller;

import com.myJiraApplicarion.javaAPI.Jira.model.User;
import com.myJiraApplicarion.javaAPI.Jira.repository.UserRepo;
import com.myJiraApplicarion.javaAPI.Jira.config.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        userRepo.save(user);
        return "User Registered Successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User dbUser = userRepo.findByUsername(user.getUsername()).orElse(null);

        if (dbUser != null && dbUser.getPassword().equals(user.getPassword())) {
            return jwtUtil.generateToken(user.getUsername());
        }

        return "Invalid Credentials";
    }
    
    @PostMapping("/signup")
    public String signup(@RequestBody User user) {

        // Check if username already exists
        if (userRepo.findByUsername(user.getUsername()).isPresent()) {
            return "Username already exists";
        }

        // Check if email already exists
        if (userRepo.findByEmailAddress(user.getEmailAddress()).isPresent()) {
            return "Email already registered";
        }

        // Save new user
        userRepo.save(user);

        return "Signup successful";
    }
}
