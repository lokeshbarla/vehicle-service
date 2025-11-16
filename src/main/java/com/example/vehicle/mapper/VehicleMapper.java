package com.example.vehicle.mapper;

import org.springframework.stereotype.Component;

import com.example.vehicle.dto.VehicleDTO;
import com.example.vehicle.entity.VehicleEntity;

@Component
public class VehicleMapper {

	
	 public VehicleDTO toDTO(VehicleEntity entity) {
	        VehicleDTO dto = new VehicleDTO();
	        dto.setId(entity.getId());
	        dto.setVehicleName(entity.getVehicleName());
	        dto.setVehicleNumber(entity.getVehicleNumber());
	        dto.setType(entity.getType());
	        dto.setModel(entity.getModel());
	        return dto;
	    }

	    public VehicleEntity toEntity(VehicleDTO dto) {
	        VehicleEntity entity = new VehicleEntity();
	        entity.setId(dto.getId());
	        entity.setVehicleName(dto.getVehicleName());
	        entity.setVehicleNumber(dto.getVehicleNumber());
	        entity.setType(dto.getType());
	        entity.setModel(dto.getModel());
	        return entity;
	    }
}
