package com.tka.vehiclerentalsystem.service;

import java.util.List;

import com.tka.vehiclerentalsystem.entity.Rental;

public interface RentalService {
	
	public void addRental(Rental rental, int vehicleId, int customerId);
	public List<Rental> getAllRental();
	public void getRentalById(int id);
	public void deleteRentalById(int id);
	
}
