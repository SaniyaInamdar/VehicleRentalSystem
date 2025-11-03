package com.tka.vehiclerentalsystem.service;

import java.util.List;

import com.tka.vehiclerentalsystem.entity.Customer;

public interface CustomerService {
	
	public void addCustomer(Customer c);
	public List<Customer> getAllCustomers();
	public Customer getCustomerByID(int id);
	public void updateCustomer(int id,Customer customer);
	public void deleteCustomer(int id);
}
