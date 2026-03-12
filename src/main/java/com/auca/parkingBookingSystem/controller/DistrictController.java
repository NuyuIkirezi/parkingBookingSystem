package com.auca.parkingBookingSystem.controller;

import com.auca.parkingBookingSystem.model.District;
import com.auca.parkingBookingSystem.model.Province;
import com.auca.parkingBookingSystem.repository.DistrictRepository;
import com.auca.parkingBookingSystem.repository.ProvinceRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/districts")
public class DistrictController {
    private final DistrictRepository districtRepository;
    private final ProvinceRepository provinceRepository;

    public DistrictController(DistrictRepository districtRepository, ProvinceRepository provinceRepository) {
        this.districtRepository = districtRepository;
        this.provinceRepository = provinceRepository;
    }

    @GetMapping
    public List<District> getAll() {
        return districtRepository.findAll();
    }

    @GetMapping("/{id}")
    public District getById(@PathVariable Long id) {
        return districtRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "District not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public District create(@RequestBody District request) {
        if (request.getProvince() == null || request.getProvince().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Province is required");
        }
        Province province = provinceRepository.findById(request.getProvince().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Province not found"));

        District district = new District();
        district.setName(request.getName());
        district.setProvince(province);
        return districtRepository.save(district);
    }

    @PutMapping("/{id}")
    public District update(@PathVariable Long id, @RequestBody District request) {
        District district = districtRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "District not found"));
        district.setName(request.getName());
        return districtRepository.save(district);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!districtRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "District not found");
        }
        districtRepository.deleteById(id);
    }
}
