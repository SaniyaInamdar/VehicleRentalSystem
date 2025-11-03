package com.tka.vehiclerentalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tka.vehiclerentalsystem.entity.Customer;
import com.tka.vehiclerentalsystem.service.CustomerService;

@RestController
public class CustomerController {
	
	@Autowired
	CustomerService cs;
	
	@PostMapping("/add-customer")
	public void addCustomer(@RequestBody Customer c) {
		cs.addCustomer(c);
	}
	
	@GetMapping("/get-all-customers")
	public List<Customer> getAllCustomers(){
		return cs.getAllCustomers();
	}
	
	@GetMapping("/get-customer-by-id/{id}")
	public Customer getCustomerByID(@PathVariable int id) {
		return cs.getCustomerByID(id);
	}
	
	@PutMapping("/update-customer/{id}")
	public void updateCustomer(@PathVariable int id,@RequestBody Customer customer) {
		cs.updateCustomer(id, customer);
	}
	
	@DeleteMapping("/delete-customer/{id}")
	public void deleteCustomer(@PathVariable int id) {
		cs.deleteCustomer(id);
	}
	
}
