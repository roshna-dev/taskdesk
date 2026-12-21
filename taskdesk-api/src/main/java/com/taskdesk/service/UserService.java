package com.taskdesk.service;

import com.taskdesk.api.dto.UserResponse;
import com.taskdesk.api.exception.UserNotFoundException;
import com.taskdesk.model.User;
import com.taskdesk.repository.UserJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserJpaRepository userJpaRepository;

    public UserService(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    public List<UserResponse> getAllUsers() {
        return userJpaRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public UserResponse getUserById(Integer id){
        User user = userJpaRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User not found"));
        return convertToResponse(user);
    }
    private UserResponse convertToResponse(User user){
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }
}
