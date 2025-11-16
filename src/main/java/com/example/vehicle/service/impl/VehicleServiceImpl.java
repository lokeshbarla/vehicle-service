package com.example.vehicle.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.vehicle.dto.VehicleDTO;
import com.example.vehicle.entity.VehicleEntity;
import com.example.vehicle.mapper.VehicleMapper;
import com.example.vehicle.repository.VehicleRepository;
import com.example.vehicle.service.VehicleService;

@Service
public class VehicleServiceImpl implements VehicleService {

	 private final VehicleRepository repo;
	    private final VehicleMapper mapper;

	    public VehicleServiceImpl(VehicleRepository repo, VehicleMapper mapper) {
	        this.repo = repo;
	        this.mapper = mapper;
	    }

	    @Override
	    public VehicleDTO save(VehicleDTO dto) {
	        VehicleEntity entity = mapper.toEntity(dto);
	        return mapper.toDTO(repo.save(entity));
	    }

	    @Override
	    public VehicleDTO update(Long id, VehicleDTO dto) {
	        VehicleEntity entity = repo.findById(id).orElseThrow();
	        entity.setVehicleNumber(dto.getVehicleNumber());
	        entity.setVehicleName(dto.getVehicleName());
	        entity.setType(dto.getType());
	        entity.setModel(dto.getModel());
	        return mapper.toDTO(repo.save(entity));
	    }

	    @Override
	    public VehicleDTO getById(Long id) {
	        return mapper.toDTO(repo.findById(id).orElseThrow());
	    }

	    @Override
	    public List<VehicleDTO> getAll() {
	        return repo.findAll()
	                .stream()
	                .map(mapper::toDTO)
	                .collect(Collectors.toList());
	    }
	    @Override
	    public void delete(Long id) {
	        repo.deleteById(id);
	    }
}
