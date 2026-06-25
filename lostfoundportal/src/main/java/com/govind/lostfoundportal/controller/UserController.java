package com.govind.lostfoundportal.controller;
import com.govind.lostfoundportal.DTO.UserDTO;
import com.govind.lostfoundportal.DTO.LoginRequest;
import com.govind.lostfoundportal.DTO.LoginResponse;
import com.govind.lostfoundportal.entity.User;
import com.govind.lostfoundportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.govind.lostfoundportal.DTO.LoginResponse;
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
public UserDTO registerUser(@Valid @RequestBody User user) {
    return userService.registerUser(user);
}
    @PostMapping("/login")
public LoginResponse loginUser(@RequestBody LoginRequest request) {

    return userService.loginUser(
            request.getEmail(),
            request.getPassword()
    );
}
}
