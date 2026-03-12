package com.auca.parkingBookingSystem.controller;

import com.auca.parkingBookingSystem.model.District;
import com.auca.parkingBookingSystem.model.Sector;
import com.auca.parkingBookingSystem.repository.DistrictRepository;
import com.auca.parkingBookingSystem.repository.SectorRepository;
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
@RequestMapping("/api/v1/sectors")
public class SectorController {
    private final SectorRepository sectorRepository;
    private final DistrictRepository districtRepository;

    public SectorController(SectorRepository sectorRepository, DistrictRepository districtRepository) {
        this.sectorRepository = sectorRepository;
        this.districtRepository = districtRepository;
    }

    @GetMapping
    public List<Sector> getAll() {
        return sectorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Sector getById(@PathVariable Long id) {
        return sectorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sector not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sector create(@RequestBody Sector request) {
        if (request.getDistrict() == null || request.getDistrict().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "District is required");
        }
        District district = districtRepository.findById(request.getDistrict().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "District not found"));

        Sector sector = new Sector();
        sector.setName(request.getName());
        sector.setDistrict(district);
        return sectorRepository.save(sector);
    }

    @PutMapping("/{id}")
    public Sector update(@PathVariable Long id, @RequestBody Sector request) {
        Sector sector = sectorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sector not found"));
        sector.setName(request.getName());
        return sectorRepository.save(sector);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!sectorRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Sector not found");
        }
        sectorRepository.deleteById(id);
    }
}
