package com.shopping.user_service.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import lombok.Data;
/*
  as of now we are keeping this for hold going with two different tables
    for address and phone number separately. 
    Later we can merge both into this entity if required.
 */
@Data
@Entity
@Table(name = "user_contacts")
public class UserContact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String type; // e.g., HOME, WORK, MOBILE

    @Column(nullable = false)
    private String value; // address or phone number

    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters and Setters
}
