package com.tka.vehiclerentalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tka.vehiclerentalsystem.entity.Rental;
import com.tka.vehiclerentalsystem.service.RentalService;

@RestController
public class RentalController {

	@Autowired
	RentalService rs;
	
	@PostMapping("/add-rental/{vehicleId}/{customerId}")
	public void addRental(@RequestBody Rental rental,@PathVariable int vehicleId,@PathVariable int customerId) {
		rs.addRental(rental, vehicleId, customerId);
	}
	
	@GetMapping("/get-all-rental")
	public List<Rental> getAllRental(){
		return rs.getAllRental();
	}
	
	@GetMapping("/get-rental-by-id/{id}")
	public void getRentalById(@PathVariable int id) {
		rs.getRentalById(id);
	}
	
	@DeleteMapping("/delete-rental-by-id/{id}")
	public void deleteRentalById(@PathVariable int id) {
		rs.deleteRentalById(id);
	}
}
