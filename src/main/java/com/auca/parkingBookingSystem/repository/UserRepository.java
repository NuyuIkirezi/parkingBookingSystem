package com.auca.parkingBookingSystem.repository;

import com.auca.parkingBookingSystem.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmailIgnoreCase(String email);
    Page<User> findByProvince_CodeIgnoreCase(String code, Pageable pageable);
    Page<User> findByProvince_NameIgnoreCase(String name, Pageable pageable);
}
