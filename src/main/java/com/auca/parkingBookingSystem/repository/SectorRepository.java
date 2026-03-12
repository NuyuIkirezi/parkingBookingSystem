package com.auca.parkingBookingSystem.repository;

import com.auca.parkingBookingSystem.model.Sector;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SectorRepository extends JpaRepository<Sector, Long> {
}
