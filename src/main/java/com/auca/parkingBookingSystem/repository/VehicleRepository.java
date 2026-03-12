package com.auca.parkingBookingSystem.repository;

import com.auca.parkingBookingSystem.model.Vehicle;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    boolean existsByPlateNumberIgnoreCase(String plateNumber);
    Optional<Vehicle> findByPlateNumberIgnoreCase(String plateNumber);
}
