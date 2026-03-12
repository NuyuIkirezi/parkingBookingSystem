package com.auca.parkingBookingSystem.repository;

import com.auca.parkingBookingSystem.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    boolean existsByUserId(Long userId);
}
