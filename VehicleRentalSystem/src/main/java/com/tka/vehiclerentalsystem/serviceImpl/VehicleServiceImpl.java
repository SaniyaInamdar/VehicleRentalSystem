package com.tka.vehiclerentalsystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.vehiclerentalsystem.entity.Vehicle;
import com.tka.vehiclerentalsystem.repository.VehicleRepository;
import com.tka.vehiclerentalsystem.service.VehicleService;

@Service
public class VehicleServiceImpl implements VehicleService {

	@Autowired
	VehicleRepository vr;
	
	@Override
	public void addVehicle(Vehicle v) {
		vr.save(v);
	}

	@Override
	public List<Vehicle> getAllVehicles() {
		return vr.findAll();
	}

	@Override
	public Vehicle getVehiclesByID(int id) {
		return vr.findById(id).orElse(null);
	}

	@Override
	public void updateVehicle(int id, Vehicle vehicle) {	
		if(vr.existsById(id)) {
			Vehicle  existingVehicle=vr.findById(id).orElse(null);
			if( existingVehicle!=null) {
				    existingVehicle.setBrand(vehicle.getBrand());
		            existingVehicle.setModel(vehicle.getModel());
		            existingVehicle.setType(vehicle.getType());
		            existingVehicle.setBaserate(vehicle.getBaserate());
		            existingVehicle.setAvailable(vehicle.isAvailable());
			}
			vr.save(vehicle);
		}
	}

	@Override
	public void deleteVehicle(int id) {
		vr.deleteById(id);
	}

}
