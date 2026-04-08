package com.workshop.controller;

import com.workshop.model.User;
import com.workshop.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        return service.register(user);
    }

    @PostMapping("/login")
    public Optional<User> login(@RequestBody User user){
        return service.login(user.getEmail(), user.getPassword());
    }
}