package com.example.identityservice.service;

import com.example.identityservice.dto.request.UserRequest;
import com.example.identityservice.dto.request.UserUpdateRequest;
import com.example.identityservice.dto.response.UserResponse;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;


public interface UserService {
    UserResponse createUser(UserRequest request);
    UserResponse updateUser(String userId, UserUpdateRequest updateRequest);

    @PreAuthorize("hasRole('ADMIN')")
    List<UserResponse> getUsers();

    UserResponse getMyInfo();

}
