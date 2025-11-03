package com.tka.vehiclerentalsystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.vehiclerentalsystem.entity.Customer;
import com.tka.vehiclerentalsystem.repository.CustomerRepository;
import com.tka.vehiclerentalsystem.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	CustomerRepository cr;

	@Override
	public void addCustomer(Customer c) {
		cr.save(c);
	}

	@Override
	public List<Customer> getAllCustomers() {
		return cr.findAll();
	}

	@Override
	public Customer getCustomerByID(int id) {
		return cr.findById(id).orElse(null);
	}

	@Override
	public void updateCustomer(int id, Customer customer) {
		if (cr.existsById(id)) {
			Customer existing = cr.findById(id).orElse(null);
			if (existing != null) {
				existing.setEmail(customer.getEmail());
				existing.setName(customer.getName());
				existing.setPhone(customer.getPhone());
				existing.setLicencenumber(customer.getLicencenumber());
			}
		}
		cr.save(customer);
	}

	@Override
	public void deleteCustomer(int id) {
		cr.deleteById(id);
	}

}
