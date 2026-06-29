package com.smartfood.controller;

import com.smartfood.entity.User;
import com.smartfood.repository.UserRepository;
import com.smartfood.service.FoodListingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class VolunteerController {

    private final FoodListingService foodService;
    private final UserRepository userRepository;

    @GetMapping("/volunteer-dashboard")
    public String volunteerDashboard(Authentication authentication,
                                     Model model) {

        User volunteer = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Volunteer not found"));

        model.addAttribute("foods",
                foodService.getVolunteerFood(volunteer.getId()));

        return "volunteer-dashboard";
    }

    @PostMapping("/pickup/{id}")
    public String pickup(@PathVariable Long id) {

        foodService.pickupFood(id);

        return "redirect:/volunteer-dashboard";
    }

    @PostMapping("/deliver/{id}")
    public String deliver(@PathVariable Long id) {

        foodService.deliverFood(id);

        return "redirect:/volunteer-dashboard";
    }

}