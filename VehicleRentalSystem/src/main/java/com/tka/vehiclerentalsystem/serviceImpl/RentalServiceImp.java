package com.tka.vehiclerentalsystem.serviceImpl;

import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tka.vehiclerentalsystem.entity.Customer;
import com.tka.vehiclerentalsystem.entity.Rental;
import com.tka.vehiclerentalsystem.entity.Vehicle;
import com.tka.vehiclerentalsystem.repository.CustomerRepository;
import com.tka.vehiclerentalsystem.repository.RentalRepository;
import com.tka.vehiclerentalsystem.repository.VehicleRepository;
import com.tka.vehiclerentalsystem.service.RentalService;

@Service
public class RentalServiceImp implements RentalService{

	@Autowired
	RentalRepository rr;
	
	@Autowired
    VehicleRepository vr;
	
	@Autowired
	CustomerRepository cr;
	
	public void addRental(Rental rental, int vehicleId, int customerId) {
		Vehicle v= vr.findById(vehicleId).orElse(null);
		Customer c=cr.findById(customerId).orElse(null);
		
		if(v==null || c==null) {
			System.out.println("Invalid Vehicle or customer ID!");
		}
		
		long days= ChronoUnit.DAYS.between(rental.getRenatldate(), rental.getReturndate());
		if(days<=0) {
			System.out.println("Return date must be after rental date !");
		}
		
		double totalcost=days * v.getBaserate();
		
		rental.setCustomer(c);
		rental.setVehicle(v);
		rental.setTotalcost(totalcost);
		
		rr.save(rental);
		
	}
	
	public List<Rental> getAllRental(){
		return rr.findAll();
	}
	
	public void getRentalById(int id) {
		rr.findById(id).orElse(null);
	}
	
	public void deleteRentalById(int id) {
		rr.deleteById(id);
	}

	
}
