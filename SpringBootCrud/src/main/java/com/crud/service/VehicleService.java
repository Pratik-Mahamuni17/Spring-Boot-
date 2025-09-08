package com.crud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.entities.Vehicle;
import com.crud.repository.VehicleRepository;

@Service
public class VehicleService {
	
	@Autowired
	VehicleRepository vehiclerepository;
	
	public void addVehicle(Vehicle v) {
		vehiclerepository.save(v);
	}
	
	public Vehicle getVehicleById(int id) {
		return vehiclerepository.getVehicleById(id);
	}
	
}
