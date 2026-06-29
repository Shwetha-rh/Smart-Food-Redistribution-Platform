package com.smartfood.controller;

import com.smartfood.entity.FoodListing;
import com.smartfood.entity.Role;
import com.smartfood.repository.FoodListingRepository;
import com.smartfood.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final UserRepository userRepository;
    private final FoodListingRepository foodRepository;

    // =========================
    // HOME PAGE
    // =========================

    @GetMapping("/")
    public String home(Model model) {

        List<FoodListing> foods = foodRepository.findAll();

        long totalMeals = foods.stream()
                .mapToLong(food ->
                        food.getServings() == null ? 0 : food.getServings())
                .sum();

        model.addAttribute("totalDonations", foods.size());

        model.addAttribute("totalNGOs",
                userRepository.findByRole(Role.NGO).size());

        model.addAttribute("totalVolunteers",
                userRepository.findByRole(Role.VOLUNTEER).size());

        model.addAttribute("totalMeals", totalMeals);

        return "index";
    }

    // =========================
    // ABOUT PAGE
    // =========================

    @GetMapping("/about")
    public String about() {

        return "about";

    }

}