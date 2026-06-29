package com.smartfood.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who receives notification
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    // Example: Food Claimed
    private String title;

    // Example:
    // Helping Hands NGO claimed your donation.
    @Column(length = 1000)
    private String message;

    // DONATION
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_id")
    private FoodListing food;

    // unread / read
    private boolean read;

    private LocalDateTime createdAt;

}