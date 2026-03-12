package com.auca.parkingBookingSystem.service;

import com.auca.parkingBookingSystem.model.Province;
import com.auca.parkingBookingSystem.repository.ProvinceRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LocationService {
    private final ProvinceRepository provinceRepository;

    public LocationService(ProvinceRepository provinceRepository) {
        this.provinceRepository = provinceRepository;
    }

    @Transactional(readOnly = true)
    public List<Province> getHierarchy() {
        return provinceRepository.findAll();
    }
}
