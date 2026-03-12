package com.auca.parkingBookingSystem.service;

import com.auca.parkingBookingSystem.model.Booking;
import com.auca.parkingBookingSystem.model.BookingStatus;
import com.auca.parkingBookingSystem.model.Vehicle;
import com.auca.parkingBookingSystem.repository.BookingRepository;
import com.auca.parkingBookingSystem.repository.VehicleRepository;
import com.auca.parkingBookingSystem.repository.VillageRepository;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final VehicleRepository vehicleRepository;
    private final VillageRepository villageRepository;

    public BookingService(
            BookingRepository bookingRepository,
            VehicleRepository vehicleRepository,
            VillageRepository villageRepository
    ) {
        this.bookingRepository = bookingRepository;
        this.vehicleRepository = vehicleRepository;
        this.villageRepository = villageRepository;
    }

    @Transactional
    public Booking createBooking(Booking request) {
        if (request.getVehicle() == null || request.getVehicle().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vehicle is required");
        }
        if (request.getVillage() == null || request.getVillage().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Village is required");
        }

        Vehicle vehicle = vehicleRepository.findById(request.getVehicle().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle not found"));
        var village = villageRepository.findById(request.getVillage().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Village not found"));

        LocalDateTime startTime = request.getStartTime();
        LocalDateTime endTime = request.getEndTime();
        if (endTime.isBefore(startTime) || endTime.isEqual(startTime)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "End time must be after start time");
        }

        Booking booking = new Booking();
        booking.setVehicle(vehicle);
        booking.setVillage(village);
        booking.setStartTime(startTime);
        booking.setEndTime(endTime);
        booking.setStatus(BookingStatus.ACTIVE);

        return bookingRepository.save(booking);
    }
}
