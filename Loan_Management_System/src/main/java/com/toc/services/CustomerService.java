package com.toc.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.toc.entitys.Customer;
import com.toc.repository.CustomerRepository;

@Service
public class CustomerService {
	@Autowired
	private CustomerRepository customerrepo;
	
	public Customer createCustomer(Customer customer) {
		if(customerrepo.existsByPanNumber(customer.getPanNumber())) {
			throw new RuntimeException("PAN aready register !! ");
		}
		return customerrepo.save(customer);
	}
	
	
	public Customer getcustomerById(long customerid) {
		return customerrepo.findById(customerid).orElseThrow(()-> new RuntimeException("Customer not Found"));
	}
	
	public Optional<Customer> getByPan(String panNumber) {
		return customerrepo.findByPanNumber(panNumber);
	}
	
	public List<Customer> findall() {
		return customerrepo.findAll();
		
	}

}
