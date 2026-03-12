package com.auca.parkingBookingSystem.controller;

import com.auca.parkingBookingSystem.model.Province;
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
@RequestMapping("/api/v1/provinces")
public class ProvinceController {
    private final ProvinceRepository provinceRepository;

    public ProvinceController(ProvinceRepository provinceRepository) {
        this.provinceRepository = provinceRepository;
    }

    @GetMapping
    public List<Province> getAll() {
        return provinceRepository.findAll();
    }

    @GetMapping("/{id}")
    public Province getById(@PathVariable Long id) {
        return provinceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Province not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Province create(@RequestBody Province request) {
        if (request.getCode() == null || request.getCode().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Province code is required");
        }
        if (provinceRepository.existsByCodeIgnoreCase(request.getCode())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Province code already exists");
        }
        Province province = new Province();
        province.setName(request.getName());
        province.setCode(request.getCode());
        return provinceRepository.save(province);
    }

    @PutMapping("/{id}")
    public Province update(@PathVariable Long id, @RequestBody Province request) {
        Province province = provinceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Province not found"));
        province.setName(request.getName());
        if (request.getCode() != null && !request.getCode().isBlank()) {
            province.setCode(request.getCode());
        }
        return provinceRepository.save(province);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!provinceRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Province not found");
        }
        provinceRepository.deleteById(id);
    }
}
