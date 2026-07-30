package com.fitness.userservice.service;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import jakarta.validation.Valid;
import com.fitness.userservice.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public UserResponse register(@Valid RegisterRequest request) {
        User user=new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setFirstname(request.getFirstName());
        user.setLastname(request.getLastName());
    }
}
