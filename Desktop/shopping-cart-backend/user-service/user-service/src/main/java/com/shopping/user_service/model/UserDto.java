package com.shopping.user_service.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class UserDto {

    private Long id;
    private String name;
    private Integer age;
    private String username;
    private String roles; // comma-separated roles
    private Boolean isActive;
    private LocalDateTime lastLogin;
    private String password;

    // For relationships, you can include simplified versions or IDs if needed
    // Example: private List<Long> addressIds;
    // Example: private List<Long> phoneNumberIds;
    // Or keep as lists if DTOs for Address and PhoneNumber exist
    private List<AddressDto> addresses; // Assuming AddressDto exists
    private List<PhoneNumberDto> phoneNumbers; // Assuming PhoneNumberDto exists

    // Getters & Setters are handled by @Data
}