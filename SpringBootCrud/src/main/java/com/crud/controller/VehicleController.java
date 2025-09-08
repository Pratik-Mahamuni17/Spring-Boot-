package com.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.entities.Vehicle;
import com.crud.service.VehicleService;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {
	
	@Autowired
	VehicleService vehicleservice;
	
	@PostMapping("/addvehicle")
	public String addVehicle(@RequestBody Vehicle v) {
		vehicleservice.addVehicle(v);
		return "Vehicle added Successfully...";
	}
	
	@GetMapping("/getvehiclebyid/{id}")
	public Vehicle getVehicleById(@PathVariable int id) {
		return vehicleservice.getVehicleById(id);
	}
}
