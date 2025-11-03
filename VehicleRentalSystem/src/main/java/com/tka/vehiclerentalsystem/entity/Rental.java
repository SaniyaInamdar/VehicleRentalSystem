package com.tka.vehiclerentalsystem.entity;

import java.sql.Date;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;

/*id

Customer customer → (ManyToOne relation)

Vehicle vehicle → (ManyToOne relation)

rentalDate

returnDate

totalCost*/

@Entity
@Data
public class Rental {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private LocalDate renatldate;
	private LocalDate returndate;
	private double totalcost;
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	Customer customer;
	
	@ManyToOne
	@JoinColumn(name="vehicle_id")
	Vehicle vehicle;
	
}
