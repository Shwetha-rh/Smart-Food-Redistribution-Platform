package com.smartfood.service;

import com.smartfood.dto.FoodRequest;
import com.smartfood.entity.FoodListing;

import java.util.List;

public interface FoodListingService {

    void saveFood(FoodRequest request, String email);

    List<FoodListing> getAvailableFood();

    void claimFood(Long foodId, String email);

    List<FoodListing> getClaimedFood();

    FoodListing getFoodById(Long id);

    // Volunteer Assignment
    void assignVolunteer(Long foodId, Long volunteerId);

    // Volunteer Dashboard
    List<FoodListing> getVolunteerFood(Long volunteerId);

    // Volunteer Actions
    void pickupFood(Long foodId);

    void deliverFood(Long foodId);
List<FoodListing> getDonorFood(Long donorId);
}