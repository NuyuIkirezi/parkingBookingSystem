package com.auca.parkingBookingSystem.repository;

import com.auca.parkingBookingSystem.model.Booking;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByVehicleId(Long vehicleId);
    List<Booking> findByVillageId(Long villageId);
}
