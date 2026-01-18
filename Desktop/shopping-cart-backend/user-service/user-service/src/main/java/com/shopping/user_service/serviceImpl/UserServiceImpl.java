package com.shopping.user_service.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shopping.user_service.entity.User;
import com.shopping.user_service.model.UserDto;
import com.shopping.user_service.repository.UserRepo;
import com.shopping.user_service.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepository;

    // ---------------- GET USER BY ID ----------------
    @Override
    public UserDto getUserById(Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        return userOpt.map(this::mapToDto).orElse(null);
    }

    // ---------------- ADD USER ----------------
    @Override
    public UserDto addUser(UserDto userDto) {
        User user = mapToEntity(userDto);
        user.setIsActive(true);
        user.setLastLogin(LocalDateTime.now());
        User savedUser = userRepository.save(user);
        return mapToDto(savedUser);
    }

    // ---------------- UPDATE USER ----------------
    @Override
    public UserDto updateUser(UserDto userDto) {
        Optional<User> userOpt = userRepository.findById(userDto.getId());
        if (userOpt.isEmpty()) return null;

        User user = userOpt.get();
        // Update only fields that are allowed to change
        user.setName(userDto.getName());
        user.setAge(userDto.getAge());
        user.setUsername(userDto.getUsername());
        user.setPassword(userDto.getPassword());
        user.setRoles(userDto.getRoles());
        user.setIsActive(userDto.getIsActive());

        User updatedUser = userRepository.save(user);
        return mapToDto(updatedUser);
    }

    // ---------------- DELETE USER ----------------
    @Override
    public boolean deleteUser(Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) return false;

        userRepository.deleteById(userId);
        return true;
    }

    // ---------------- GET ALL USERS ----------------
    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    // ---------------- MAPPING METHODS ----------------
    private UserDto mapToDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setAge(user.getAge());
        dto.setUsername(user.getUsername());
        dto.setPassword(user.getPassword());
        dto.setRoles(user.getRoles());
        dto.setIsActive(user.getIsActive());
        dto.setLastLogin(user.getLastLogin());
        return dto;
    }

    private User mapToEntity(UserDto dto) {
        User user = new User();
        user.setId(dto.getId());
        user.setName(dto.getName());
        user.setAge(dto.getAge());
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setRoles(dto.getRoles());
        user.setIsActive(dto.getIsActive());
        user.setLastLogin(dto.getLastLogin());
        return user;
    }
}

