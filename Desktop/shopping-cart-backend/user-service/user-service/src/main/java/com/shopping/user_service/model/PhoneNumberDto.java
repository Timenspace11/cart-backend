package com.shopping.user_service.model;

import lombok.Data;

@Data
public class PhoneNumberDto {

    private Long id;
    private String number;
    private String type; // mobile/home/work

    // Getters & Setters are handled by @Data
}