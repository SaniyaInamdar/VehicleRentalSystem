package com.tka.vehiclerentalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tka.vehiclerentalsystem.entity.Vehicle;
import com.tka.vehiclerentalsystem.service.VehicleService;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

	@Autowired
	VehicleService vs;	
	
	@PostMapping("/add")
	public void addVehicle(@RequestBody Vehicle v) {
		vs.addVehicle(v);
	}

	@GetMapping("/getall")
	public List<Vehicle> getAllVehicles() {
		return vs.getAllVehicles();
	}
	
	@GetMapping("/get/{id}")
	public Vehicle getVehiclesByID(@PathVariable int id) {
		return vs.getVehiclesByID(id);
	}

	@PutMapping("/update/{id}")
	public void updateVehicle(@PathVariable int id, @RequestBody  Vehicle vehicle) {	
		vs.updateVehicle(id, vehicle);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteVehicle(@PathVariable int id) {
		vs.deleteVehicle(id);
	}
	
}
