package com.toc.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.toc.DTO.CustomerRequestDTO;
import com.toc.DTO.CustomerResponseDTO;
import com.toc.entitys.Customer;
import com.toc.entitys.User;
import com.toc.services.CustomerService;
import com.toc.services.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
public class CustomerController {
	
	@Autowired
	private CustomerService customerservice;
	@Autowired
	private UserService userservice;
	
	@PostMapping
	public CustomerResponseDTO createCustomer(@RequestBody CustomerRequestDTO customer) {
		
	
		Customer cust= new Customer();
	
		cust.setFullname(customer.getFullname());
		cust.setEmail(customer.getEmail());
		cust.setMobaile(customer.getMobail());
		cust.setIncome(customer.getIncome());
		cust.setCreditScore(customer.getCreditScore());
		cust.setPanNumber(customer.getPanNumber());
		cust.setEmploymenttype(customer.getEmploymenttype());
	
		// set user and customer connection 
//		User user=	userservice.findById(customer.getUserId());
//		cust.setUser(user);
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String name = auth.getName();
		User user=userservice.findByUsername(name);
		
		cust.setUser(user);
		
		
		Customer save= customerservice.createCustomer(cust);
		
		CustomerResponseDTO response=new CustomerResponseDTO();
		response.setFullname(save.getFullname());
		response.setEmail(save.getEmail());
		response.setCustomerId(save.getCustomerid());
		 
		return response;
	
	}
	
	@GetMapping("/getcustomer/{id}")
	public Customer getcustomer(@PathVariable long id) {
		return customerservice.getcustomerById(id);
	}
	
	@GetMapping("/panNumber/{panNumber}")
	public Optional<Customer> getpannumber(@PathVariable String panNumber) {
		return customerservice.getByPan(panNumber);
	}
	@GetMapping
	public List<Customer> findall(){
		return customerservice.findall();
	}

}
