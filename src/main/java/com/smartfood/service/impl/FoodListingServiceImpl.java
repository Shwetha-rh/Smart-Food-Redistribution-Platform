package com.smartfood.service.impl;

import com.smartfood.dto.FoodRequest;
import com.smartfood.entity.FoodListing;
import com.smartfood.entity.FoodStatus;
import com.smartfood.entity.User;
import com.smartfood.repository.FoodListingRepository;
import com.smartfood.repository.UserRepository;
import com.smartfood.service.FoodListingService;
import com.smartfood.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodListingServiceImpl implements FoodListingService {

    private final FoodListingRepository repository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    /* =========================
            SAVE FOOD
    ========================= */

    @Override
    public void saveFood(FoodRequest request, String email) {

        User donor = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        FoodListing food = FoodListing.builder()

                .foodTitle(request.getFoodTitle())
                .description(request.getDescription())
                .foodType(request.getFoodType())
                .quantityKg(request.getQuantityKg())
                .servings(request.getServings())

                .donor(donor)
                .donorName(donor.getFullName())
                .phoneNumber(donor.getPhoneNumber())

                .pickupAddress(request.getPickupAddress())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .city(request.getCity())
                .state(request.getState())
                .pincode(request.getPincode())

                .pickupStartTime(request.getPickupStartTime())
                .pickupEndTime(request.getPickupEndTime())
                .expiryTime(request.getExpiryTime())

                .status(FoodStatus.AVAILABLE)

                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())

                .build();

        repository.save(food);

    }

    /* =========================
        AVAILABLE FOOD
    ========================= */

    @Override
    public List<FoodListing> getAvailableFood() {

        return repository.findByStatus(FoodStatus.AVAILABLE);

    }

    /* =========================
            CLAIM FOOD
    ========================= */

    @Override
    public void claimFood(Long foodId, String email) {

        FoodListing food = repository.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        User ngo = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("NGO not found"));

        food.setClaimedBy(ngo);

        food.setStatus(FoodStatus.CLAIMED);

        food.setClaimedAt(LocalDateTime.now());

        food.setUpdatedAt(LocalDateTime.now());

        repository.save(food);

        // Notify Donor

        notificationService.createNotification(

                food.getDonor(),

                "🍛 Food Claimed",

                ngo.getFullName() +
                        " has claimed your donation: " +
                        food.getFoodTitle(),

                food

        );

    }

    /* =========================
        CLAIMED FOOD
    ========================= */

    @Override
    public List<FoodListing> getClaimedFood() {

        return repository.findByStatus(FoodStatus.CLAIMED);

    }

    /* =========================
        FOOD DETAILS
    ========================= */

    @Override
    public FoodListing getFoodById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found"));

    }

    /* =========================
        ASSIGN VOLUNTEER
    ========================= */

    @Override
    public void assignVolunteer(Long foodId, Long volunteerId) {

        FoodListing food = repository.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        User volunteer = userRepository.findById(volunteerId)
                .orElseThrow(() -> new RuntimeException("Volunteer not found"));

        food.setVolunteer(volunteer);

        // Keep status as CLAIMED until pickup
        food.setStatus(FoodStatus.CLAIMED);

        food.setUpdatedAt(LocalDateTime.now());

        repository.save(food);
                // Notify Donor

        notificationService.createNotification(

                food.getDonor(),

                "🚚 Volunteer Assigned",

                volunteer.getFullName() +
                        " has been assigned to collect your donation.",

                food

        );

    }

    /* =========================
        VOLUNTEER DASHBOARD
    ========================= */

    @Override
    public List<FoodListing> getVolunteerFood(Long volunteerId) {

        User volunteer = userRepository.findById(volunteerId)
                .orElseThrow(() -> new RuntimeException("Volunteer not found"));

        return repository.findByVolunteer(volunteer);

    }

    /* =========================
            PICKUP FOOD
    ========================= */

    @Override
    public void pickupFood(Long foodId) {

        FoodListing food = repository.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        food.setStatus(FoodStatus.PICKED_UP);

        food.setUpdatedAt(LocalDateTime.now());

        repository.save(food);

        // Notify Donor

        notificationService.createNotification(

                food.getDonor(),

                "📦 Food Picked Up",

                "Your donation has been picked up by the volunteer.",

                food

        );

    }

    /* =========================
        DELIVER FOOD
    ========================= */

    @Override
    public void deliverFood(Long foodId) {

        FoodListing food = repository.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        food.setStatus(FoodStatus.DELIVERED);

        food.setDeliveredAt(LocalDateTime.now());

        food.setUpdatedAt(LocalDateTime.now());

        repository.save(food);

        // Notify Donor

        notificationService.createNotification(

                food.getDonor(),

                "❤️ Donation Delivered",

                "Your donated food has been successfully delivered. Thank you for helping the community!",

                food

        );

    }

    /* =========================
        DONOR DONATIONS
    ========================= */

    @Override
    public List<FoodListing> getDonorFood(Long donorId) {

        User donor = userRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        return repository.findByDonor(donor);

    }

}