package com.smartfood.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "food_listings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // FOOD DETAILS
    // =========================

    private String foodTitle;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    private FoodType foodType;

    private Double quantityKg;

    private Integer servings;

    // =========================
    // DONOR (Logged-in User)
    // =========================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donor_id")
    private User donor;

    // Temporary fields (we'll remove these later)
    private String donorName;

    private String phoneNumber;

    // =========================
    // PICKUP DETAILS
    // =========================

    private String pickupAddress;

    private Double latitude;

    private Double longitude;

    private String city;

    private String state;

    private String pincode;

    // =========================
    // TIME DETAILS
    // =========================

    private LocalDateTime pickupStartTime;

    private LocalDateTime pickupEndTime;

    private LocalDateTime expiryTime;

    // =========================
    // FOOD STATUS
    // =========================

    @Enumerated(EnumType.STRING)
    private FoodStatus status;

    // =========================
    // NGO WHO CLAIMED
    // =========================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "claimed_by_user_id")
    private User claimedBy;

    // =========================
    // VOLUNTEER
    // =========================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "volunteer_user_id")
    private User volunteer;

    // =========================
    // TRACKING
    // =========================

    private LocalDateTime claimedAt;

    private LocalDateTime deliveredAt;

    // =========================
    // AUDIT
    // =========================

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}