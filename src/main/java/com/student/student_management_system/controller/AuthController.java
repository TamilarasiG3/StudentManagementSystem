package com.student.student_management_system.controller;

import com.student.student_management_system.entity.User;
import com.student.student_management_system.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public String register(@Valid @RequestBody User user){
        userService.registerUser(user);
        return "User registered successully";
    }
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        return userService.loginUser(username, password);
    }
}
