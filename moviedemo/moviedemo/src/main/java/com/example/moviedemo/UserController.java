package com.example.moviedemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.moviedemo.User;
import com.example.moviedemo.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;


    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        boolean isValid = userService.login(user.getUsername(), user.getPassword());

        if (isValid) {
            return "Login Successful";
        } else {
            return "Invalid Credentials";
        }
    }
}