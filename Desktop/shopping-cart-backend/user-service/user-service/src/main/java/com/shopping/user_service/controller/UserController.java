package com.shopping.user_service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.shopping.user_service.model.UserDto;
import com.shopping.user_service.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // ---------------- GET USER DETAILS ----------------
    @GetMapping("/userDetails")
    public ResponseEntity<Map<String, Object>> getUserDetails(@RequestParam("userId") Long userId) {
        Map<String, Object> finalResponse = new HashMap<>();
        UserDto userDto = userService.getUserById(userId);

        if (userDto == null) {
            finalResponse.put("status", "error");
            finalResponse.put("message", "User not found");
            return ResponseEntity.status(404).body(finalResponse);
        }

        finalResponse.put("status", "success");
        finalResponse.put("data", userDto);
        return ResponseEntity.ok(finalResponse);
    }

    // ---------------- ADD USER ----------------
    @PutMapping("/addUser")
    public ResponseEntity<Map<String, Object>> addUser(@RequestBody UserDto userDetails) {
        Map<String, Object> finalResponse = new HashMap<>();
        UserDto savedUser = userService.addUser(userDetails);

        finalResponse.put("status", "success");
        finalResponse.put("data", savedUser);
        return ResponseEntity.ok(finalResponse);
    }

    // ---------------- UPDATE USER ----------------
    @PutMapping("/updateUser")
    public ResponseEntity<Map<String, Object>> updateUser(@RequestBody UserDto userDetails) {
        Map<String, Object> finalResponse = new HashMap<>();
        UserDto updatedUser = userService.updateUser(userDetails);

        if (updatedUser == null) {
            finalResponse.put("status", "error");
            finalResponse.put("message", "User not found");
            return ResponseEntity.status(404).body(finalResponse);
        }

        finalResponse.put("status", "success");
        finalResponse.put("data", updatedUser);
        return ResponseEntity.ok(finalResponse);
    }

    // ---------------- DELETE USER ----------------
    @DeleteMapping("/deleteUser")
    public ResponseEntity<Map<String, Object>> deleteUser(@RequestParam Long userId) {
        Map<String, Object> finalResponse = new HashMap<>();
        boolean deleted = userService.deleteUser(userId);

        if (!deleted) {
            finalResponse.put("status", "error");
            finalResponse.put("message", "User not found");
            return ResponseEntity.status(404).body(finalResponse);
        }

        finalResponse.put("status", "success");
        finalResponse.put("message", "User deleted successfully");
        return ResponseEntity.ok(finalResponse);
    }

    // ---------------- LIST ALL USERS ----------------
    @GetMapping("/all")
    public ResponseEntity<Map<String, Object>> getAllUsers() {
        Map<String, Object> finalResponse = new HashMap<>();
        finalResponse.put("status", "success");
        finalResponse.put("data", userService.getAllUsers());
        return ResponseEntity.ok(finalResponse);
    }
}
