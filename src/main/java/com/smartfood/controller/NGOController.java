package com.smartfood.controller;

import com.smartfood.entity.FoodListing;
import com.smartfood.entity.FoodStatus;
import com.smartfood.service.FoodListingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class NGOController {

    private final FoodListingService foodService;

    @GetMapping("/ngo-dashboard")
    public String ngoDashboard(Model model) {

        List<FoodListing> available =
                foodService.getAvailableFood();

        List<FoodListing> claimed =
                foodService.getClaimedFood();

        long availableCount = available.size();

        long claimedCount = claimed.size();

        long volunteerAssigned = claimed.stream()
                .filter(food -> food.getVolunteer() != null)
                .count();

        long delivered = claimed.stream()
                .filter(food -> food.getStatus() == FoodStatus.DELIVERED)
                .count();

        model.addAttribute("availableCount", availableCount);
        model.addAttribute("claimedCount", claimedCount);
        model.addAttribute("volunteerAssigned", volunteerAssigned);
        model.addAttribute("deliveredCount", delivered);

        return "ngo-dashboard";
    }

}