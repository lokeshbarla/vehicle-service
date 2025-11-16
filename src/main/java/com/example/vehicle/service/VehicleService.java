package com.example.vehicle.service;

import java.util.List;

import com.example.vehicle.dto.VehicleDTO;

public interface VehicleService {

	
	  VehicleDTO save(VehicleDTO dto);

	    VehicleDTO update(Long id, VehicleDTO dto);

	    VehicleDTO getById(Long id);

	    List<VehicleDTO> getAll();

	    void delete(Long id);
}
