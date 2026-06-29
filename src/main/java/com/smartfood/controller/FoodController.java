package com.smartfood.controller;

import com.smartfood.dto.FoodRequest;
import com.smartfood.entity.Role;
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
public class FoodController {

    private final FoodListingService foodService;
    private final UserRepository userRepository;

    /* =========================
            DONATE FOOD PAGE
    ========================= */

    @GetMapping("/food")
    public String food(Model model) {

        model.addAttribute("foodRequest", new FoodRequest());

        return "food";
    }

    /* =========================
            SAVE FOOD
    ========================= */

    @PostMapping("/food")
    public String saveFood(@ModelAttribute FoodRequest request,
                           Authentication authentication) {

        foodService.saveFood(request, authentication.getName());

        return "redirect:/food?success";
    }

    /* =========================
            AVAILABLE FOOD
    ========================= */

    @GetMapping("/available-food")
    public String availableFood(Model model) {

        model.addAttribute("foods",
                foodService.getAvailableFood());

        return "available-food";
    }

    /* =========================
            CLAIM FOOD
    ========================= */

    @GetMapping("/claim/{id}")
    public String claimFood(@PathVariable Long id,
                            Authentication authentication) {

        String email = authentication.getName();

        foodService.claimFood(id, email);

        return "redirect:/my-claimed-food";
    }

    /* =========================
            MY CLAIMED FOOD
    ========================= */

    @GetMapping("/my-claimed-food")
    public String myClaimedFood(Model model) {

        model.addAttribute("foods",
                foodService.getClaimedFood());

        return "my-claimed-food";
    }

    /* =========================
            FOOD DETAILS
    ========================= */

    @GetMapping("/food-details/{id}")
    public String foodDetails(@PathVariable Long id,
                              Model model) {

        model.addAttribute("food",
                foodService.getFoodById(id));

        model.addAttribute("volunteers",
                userRepository.findByRole(Role.VOLUNTEER));

        return "food-details";
    }

    /* =========================
        ASSIGN VOLUNTEER
    ========================= */

    @PostMapping("/assign-volunteer")
    public String assignVolunteer(@RequestParam Long foodId,
                                  @RequestParam Long volunteerId) {

        foodService.assignVolunteer(foodId, volunteerId);

        return "redirect:/my-claimed-food";
    }

    /* =========================
            MY DONATIONS
    ========================= */

    @GetMapping("/my-donations")
    public String myDonations(Authentication authentication,
                              Model model) {

        User donor = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        model.addAttribute("foods",
                foodService.getDonorFood(donor.getId()));

        return "my-donations";
    }

}