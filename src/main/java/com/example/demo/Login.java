package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Login {

    // Simple login validation (hardcoded for demo)
    @PostMapping("/login")
    public String validateLogin(@RequestParam String username,
                                @RequestParam String password) {

        if ("admin".equals(username) && "1234".equals(password)) {
            return "Login Successful!";
        } else {
            return "Invalid Username or Password";
        }
    }
}