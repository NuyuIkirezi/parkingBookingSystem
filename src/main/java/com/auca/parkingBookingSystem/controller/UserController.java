package com.auca.parkingBookingSystem.controller;

import com.auca.parkingBookingSystem.model.Province;
import com.auca.parkingBookingSystem.model.Role;
import com.auca.parkingBookingSystem.model.User;
import com.auca.parkingBookingSystem.repository.ProvinceRepository;
import com.auca.parkingBookingSystem.repository.RoleRepository;
import com.auca.parkingBookingSystem.repository.UserRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserRepository userRepository;
    private final ProvinceRepository provinceRepository;
    private final RoleRepository roleRepository;

    public UserController(UserRepository userRepository, ProvinceRepository provinceRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.provinceRepository = provinceRepository;
        this.roleRepository = roleRepository;
    }

    @GetMapping
    public Page<User> getAll(
            @RequestParam(required = false) String provinceCode,
            @RequestParam(required = false) String provinceName,
            Pageable pageable
    ) {
        if (provinceCode != null && !provinceCode.isBlank()) {
            return userRepository.findByProvince_CodeIgnoreCase(provinceCode, pageable);
        }
        if (provinceName != null && !provinceName.isBlank()) {
            return userRepository.findByProvince_NameIgnoreCase(provinceName, pageable);
        }
        return userRepository.findAll(pageable);
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User request) {
        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email is required");
        }
        if (userRepository.existsByEmailIgnoreCase(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists");
        }
        if (request.getProvince() == null || request.getProvince().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Province is required");
        }

        Province province = provinceRepository.findById(request.getProvince().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Province not found"));

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setProvince(province);
        user.setRoles(resolveRoles(request.getRoles()));
        return userRepository.save(user);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (request.getEmail() != null && !request.getEmail().isBlank()
                && !request.getEmail().equalsIgnoreCase(user.getEmail())
                && userRepository.existsByEmailIgnoreCase(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists");
        }

        if (request.getFullName() != null) {
            user.setFullName(request.getFullName());
        }
        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            user.setEmail(request.getEmail());
        }
        if (request.getProvince() != null && request.getProvince().getId() != null) {
            Province province = provinceRepository.findById(request.getProvince().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Province not found"));
            user.setProvince(province);
        }
        if (request.getRoles() != null) {
            user.setRoles(resolveRoles(request.getRoles()));
        }

        return userRepository.save(user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        userRepository.deleteById(id);
    }

    private Set<Role> resolveRoles(Set<Role> roles) {
        if (roles == null || roles.isEmpty()) {
            return new HashSet<>();
        }
        Set<Role> resolved = new HashSet<>();
        for (Role role : roles) {
            if (role.getId() == null) {
                continue;
            }
            Role found = roleRepository.findById(role.getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found"));
            resolved.add(found);
        }
        return resolved;
    }
}
