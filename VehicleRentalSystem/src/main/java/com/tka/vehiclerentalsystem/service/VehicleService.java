package com.tka.vehiclerentalsystem.service;

import java.util.List;

import com.tka.vehiclerentalsystem.entity.Vehicle;

public interface VehicleService {

		public void addVehicle(Vehicle v);
		public List<Vehicle> getAllVehicles();
		public Vehicle getVehiclesByID(int id);
		public void updateVehicle(int id,Vehicle vehicle);
		public void deleteVehicle(int id);
		
}
