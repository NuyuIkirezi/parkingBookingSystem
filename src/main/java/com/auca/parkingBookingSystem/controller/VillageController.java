package com.auca.parkingBookingSystem.controller;

import com.auca.parkingBookingSystem.model.Sector;
import com.auca.parkingBookingSystem.model.Village;
import com.auca.parkingBookingSystem.repository.SectorRepository;
import com.auca.parkingBookingSystem.repository.VillageRepository;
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
@RequestMapping("/api/v1/villages")
public class VillageController {
    private final VillageRepository villageRepository;
    private final SectorRepository sectorRepository;

    public VillageController(VillageRepository villageRepository, SectorRepository sectorRepository) {
        this.villageRepository = villageRepository;
        this.sectorRepository = sectorRepository;
    }

    @GetMapping
    public List<Village> getAll() {
        return villageRepository.findAll();
    }

    @GetMapping("/{id}")
    public Village getById(@PathVariable Long id) {
        return villageRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Village not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Village create(@RequestBody Village request) {
        if (request.getSector() == null || request.getSector().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sector is required");
        }
        Sector sector = sectorRepository.findById(request.getSector().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sector not found"));

        Village village = new Village();
        village.setName(request.getName());
        village.setSector(sector);
        return villageRepository.save(village);
    }

    @PutMapping("/{id}")
    public Village update(@PathVariable Long id, @RequestBody Village request) {
        Village village = villageRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Village not found"));
        village.setName(request.getName());
        return villageRepository.save(village);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!villageRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Village not found");
        }
        villageRepository.deleteById(id);
    }
}
