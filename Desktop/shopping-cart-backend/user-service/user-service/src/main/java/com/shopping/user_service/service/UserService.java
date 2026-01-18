package com.shopping.user_service.service;

import java.util.List;
import com.shopping.user_service.model.UserDto;

public interface UserService {

    // Get a user by ID
    UserDto getUserById(Long userId);

    // Add a new user
    UserDto addUser(UserDto userDto);

    // Update an existing user
    UserDto updateUser(UserDto userDto);

    // Delete a user by ID
    boolean deleteUser(Long userId);

    // Get all users
    List<UserDto> getAllUsers();
}

