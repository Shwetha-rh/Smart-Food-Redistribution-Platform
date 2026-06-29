package com.smartfood.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class FoodImageController {

    @Value("${pexels.api.key}")
    private String apiKey;

    @GetMapping("/food-image")
    public String getFoodImage(@RequestParam String query) {

        String search = query + " food";

        String url = "https://api.pexels.com/v1/search?query="
                + search
                + "&per_page=1";

        HttpHeaders headers = new HttpHeaders();

        headers.set("Authorization", apiKey);

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        RestTemplate restTemplate =
                new RestTemplate();

        ResponseEntity<String> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        entity,
                        String.class
                );

        return response.getBody();

    }

}