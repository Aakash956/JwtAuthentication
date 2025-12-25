package com.task.jwtAuthentication.service;


import com.task.jwtAuthentication.dtos.request.UpdateUserRequest;
import com.task.jwtAuthentication.dtos.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse getCurrentUser();

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UpdateUserRequest request);

    void deleteUser(Long id);
}
