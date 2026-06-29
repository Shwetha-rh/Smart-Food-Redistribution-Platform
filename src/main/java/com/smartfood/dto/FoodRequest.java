package com.smartfood.dto;

import com.smartfood.entity.FoodType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FoodRequest {

    @NotBlank(message = "Food title is required")
    private String foodTitle;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Food type is required")
    private FoodType foodType;

    @NotNull(message = "Quantity is required")
    private Double quantityKg;

    @NotNull(message = "Servings are required")
    private Integer servings;

    @NotBlank(message = "Donor name is required")
    private String donorName;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    @NotBlank(message = "Pickup address is required")
    private String pickupAddress;

    private Double latitude;

    private Double longitude;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "Pincode is required")
    private String pincode;

    @NotNull(message = "Pickup start time is required")
    private LocalDateTime pickupStartTime;

    @NotNull(message = "Pickup end time is required")
    private LocalDateTime pickupEndTime;

    @NotNull(message = "Expiry time is required")
    private LocalDateTime expiryTime;
}

