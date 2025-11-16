package com.example.vehicle.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vehicle.dto.VehicleDTO;
import com.example.vehicle.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "http://localhost:4200")
public class VehicleController {

	private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    public VehicleDTO save(@RequestBody VehicleDTO dto) {
        return service.save(dto);
    }

    @PutMapping("/{id}")
    public VehicleDTO update(@PathVariable Long id, @RequestBody VehicleDTO dto) {
        return service.update(id, dto);
    }

    @GetMapping("/{id}")
    public VehicleDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<VehicleDTO> getAll() {
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
