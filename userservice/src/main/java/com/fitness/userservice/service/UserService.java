package com.fitness.userservice.service;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.repository.UserRepository;
import jakarta.validation.Valid;
import com.fitness.userservice.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService {
    @Autowired
    private UserRepository repository;
    public UserResponse register(@Valid RegisterRequest request) {
        if(repository.existsByEmail(request.getEmail()))
        {
            throw new RuntimeException("Email already exist");
        }
        User user=new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setFirstname(request.getFirstName());
        user.setLastname(request.getLastName());

        User savedUser=repository.save(user);
        UserResponse userResponse=new UserResponse();
        userResponse.setId(savedUser.getId());
        userResponse.setPassword(savedUser.getPassword());
        userResponse.setEmail(savedUser.getEmail());
        userResponse.setFirstname(savedUser.getFirstname());
        userResponse.setLastname(savedUser.getLastname());
        userResponse.setCreatedate(savedUser.getCreatedate());
        userResponse.setUpdatedate(savedUser.getUpdatedate());
        return userResponse;
    }

    public UserResponse getuserProfile(String userId) {
        User user=repository.findById(userId).orElseThrow(()->new RuntimeException());
        UserResponse userResponse=new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setPassword(user.getPassword());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstname(user.getFirstname());
        userResponse.setLastname(user.getLastname());
        userResponse.setCreatedate(user.getCreatedate());
        userResponse.setUpdatedate(user.getUpdatedate());

        return userResponse;


    }

    public Boolean existByUserId(String userId) {
        log.info("Calling User Validation API for userId: {}" ,userId);
        return repository.existsById(userId);
    }
}
