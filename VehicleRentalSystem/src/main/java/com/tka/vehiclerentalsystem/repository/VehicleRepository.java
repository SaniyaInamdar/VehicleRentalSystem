package com.tka.vehiclerentalsystem.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.vehiclerentalsystem.entity.Vehicle;

/*
 * 
 * JPA Automaticaaly give this functions
save(vehicle)

findAll()

findById(id)

deleteById(id)

existsById(id)*/

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

	

}
