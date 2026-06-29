package com.smartfood.controller;

import com.smartfood.entity.FoodStatus;
import com.smartfood.repository.FoodListingRepository;
import com.smartfood.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class AdminController {

    private final UserRepository userRepository;
    private final FoodListingRepository foodRepository;

    @GetMapping("/admin-dashboard")
    public String adminDashboard(Model model) {

        model.addAttribute("totalUsers",
                userRepository.count());

        model.addAttribute("totalDonations",
                foodRepository.count());

        model.addAttribute("availableFood",
                foodRepository.findByStatus(FoodStatus.AVAILABLE).size());

        model.addAttribute("claimedFood",
                foodRepository.findByStatus(FoodStatus.CLAIMED).size());

        model.addAttribute("pickedUpFood",
                foodRepository.findByStatus(FoodStatus.PICKED_UP).size());

        model.addAttribute("deliveredFood",
                foodRepository.findByStatus(FoodStatus.DELIVERED).size());

        return "admin-dashboard";
    }
}