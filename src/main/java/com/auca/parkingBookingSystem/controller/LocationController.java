package com.auca.parkingBookingSystem.controller;

import com.auca.parkingBookingSystem.model.District;
import com.auca.parkingBookingSystem.model.Province;
import com.auca.parkingBookingSystem.model.Sector;
import com.auca.parkingBookingSystem.model.Village;
import com.auca.parkingBookingSystem.repository.DistrictRepository;
import com.auca.parkingBookingSystem.repository.ProvinceRepository;
import com.auca.parkingBookingSystem.repository.SectorRepository;
import com.auca.parkingBookingSystem.repository.VillageRepository;
import com.auca.parkingBookingSystem.service.LocationService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/locations")
public class LocationController {
    private final ProvinceRepository provinceRepository;
    private final DistrictRepository districtRepository;
    private final SectorRepository sectorRepository;
    private final VillageRepository villageRepository;
    private final LocationService locationService;

    public LocationController(
            ProvinceRepository provinceRepository,
            DistrictRepository districtRepository,
            SectorRepository sectorRepository,
            VillageRepository villageRepository,
            LocationService locationService
    ) {
        this.provinceRepository = provinceRepository;
        this.districtRepository = districtRepository;
        this.sectorRepository = sectorRepository;
        this.villageRepository = villageRepository;
        this.locationService = locationService;
    }

    @PostMapping("/provinces")
    @ResponseStatus(HttpStatus.CREATED)
    public Province createProvince(@RequestBody Province request) {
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

    @PostMapping("/provinces/{provinceId}/districts")
    @ResponseStatus(HttpStatus.CREATED)
    public District createDistrict(@PathVariable Long provinceId, @RequestBody District request) {
        Province province = provinceRepository.findById(provinceId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Province not found"));

        District district = new District();
        district.setName(request.getName());
        district.setProvince(province);
        return districtRepository.save(district);
    }

    @PostMapping("/districts/{districtId}/sectors")
    @ResponseStatus(HttpStatus.CREATED)
    public Sector createSector(@PathVariable Long districtId, @RequestBody Sector request) {
        District district = districtRepository.findById(districtId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "District not found"));

        Sector sector = new Sector();
        sector.setName(request.getName());
        sector.setDistrict(district);
        return sectorRepository.save(sector);
    }

    @PostMapping("/sectors/{sectorId}/villages")
    @ResponseStatus(HttpStatus.CREATED)
    public Village createVillage(@PathVariable Long sectorId, @RequestBody Village request) {
        Sector sector = sectorRepository.findById(sectorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sector not found"));

        Village village = new Village();
        village.setName(request.getName());
        village.setSector(sector);
        return villageRepository.save(village);
    }

    @GetMapping("/hierarchy")
    public List<Province> getHierarchy() {
        return locationService.getHierarchy();
    }
}
