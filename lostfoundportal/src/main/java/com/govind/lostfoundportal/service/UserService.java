package com.govind.lostfoundportal.service;

import java.util.Optional;
import com.govind.lostfoundportal.DTO.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.govind.lostfoundportal.exception.ResourceNotFoundException;
import com.govind.lostfoundportal.entity.User;
import com.govind.lostfoundportal.repository.UserRepository;
import com.govind.lostfoundportal.security.JwtUtil;
import com.govind.lostfoundportal.DTO.LoginResponse;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // Register User
    public UserDTO registerUser(User user) {

    if (userRepository.findByEmail(user.getEmail()).isPresent()) {
        throw new RuntimeException("Email already exists");
    }

    user.setPassword(passwordEncoder.encode(user.getPassword()));

    User savedUser = userRepository.save(user);

    return new UserDTO(
            savedUser.getId(),
            savedUser.getName(),
            savedUser.getEmail(),
            savedUser.getPhone()
    );
}

    // Login User
    public LoginResponse loginUser(String email, String password) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("Email not found"));

    if (!passwordEncoder.matches(password, user.getPassword())) {
        throw new RuntimeException("Invalid Password");
    }

    String token = jwtUtil.generateToken(user.getEmail());

    return new LoginResponse(
            user.getId(),
            user.getName(),
            token
    );
}
}