package com.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.crud.entities.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
	
	//custom method
	@Query("from Vehicle v where v.id = :id")
	public Vehicle getVehicleById(@Param("id") Integer id);	
	
}
