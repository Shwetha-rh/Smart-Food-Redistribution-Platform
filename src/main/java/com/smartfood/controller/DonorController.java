package com.smartfood.controller;

import com.smartfood.entity.FoodListing;
import com.smartfood.entity.FoodStatus;
import com.smartfood.entity.User;
import com.smartfood.repository.UserRepository;
import com.smartfood.service.FoodListingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class DonorController {

    private final FoodListingService foodListingService;
    private final UserRepository userRepository;

    @GetMapping("/donor-dashboard")
    public String donorDashboard(Authentication authentication,
                                 Model model) {

        User donor = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        List<FoodListing> donations =
                foodListingService.getDonorFood(donor.getId());

        long totalDonations = donations.size();

        long totalMeals = donations.stream()
                .mapToLong(food ->
                        food.getServings() == null ? 0 : food.getServings())
                .sum();

        long delivered = donations.stream()
                .filter(food -> food.getStatus() == FoodStatus.DELIVERED)
                .count();

        long available = donations.stream()
                .filter(food -> food.getStatus() == FoodStatus.AVAILABLE)
                .count();

        model.addAttribute("userName", donor.getFullName());
        model.addAttribute("totalDonations", totalDonations);
        model.addAttribute("totalMeals", totalMeals);
        model.addAttribute("delivered", delivered);
        model.addAttribute("available", available);

        return "donor-dashboard";
    }

}