package com.smartfood.repository;

import com.smartfood.entity.FoodListing;
import com.smartfood.entity.FoodStatus;
import com.smartfood.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodListingRepository extends JpaRepository<FoodListing, Long> {

    List<FoodListing> findByStatus(FoodStatus status);

    List<FoodListing> findByVolunteer(User volunteer);

    List<FoodListing> findByClaimedBy(User claimedBy);

    List<FoodListing> findByDonor(User donor);

}