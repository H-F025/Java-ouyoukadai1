package com.example.dockerapi.controller;

import com.example.dockerapi.dto.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping
    public User getUser() {
        return new User(1, "John Doe", "john.doe@example.com");
    }
}
