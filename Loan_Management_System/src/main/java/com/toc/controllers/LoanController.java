package com.toc.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;

import com.toc.DTO.LoanApplyRequestDTO;
import com.toc.DTO.LoanApplyResponseDTO;
import com.toc.entitys.Customer;
import com.toc.entitys.LoanApplication;
import com.toc.entitys.LoanDetails;
import com.toc.services.CustomerService;
import com.toc.services.LoanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/loan")
@RequiredArgsConstructor
public class LoanController {

	@Autowired
	private LoanService loanservice;
	@Autowired
	private CustomerService customerservice;
	
	@PostMapping("/applyloan")
		//public LoanApplication applyloan( @RequestParam Long customerId ,@RequestParam double amount,@RequestParam int tenuremonth) {
		public LoanApplyResponseDTO aaplyloan(@RequestBody LoanApplyRequestDTO request) {
		
			Customer customer=customerservice.getcustomerById(request.getCustomerId());
			
			LoanApplication loanapplication =loanservice.applyLoan(customer, 
					request.getLoanammount(), 
					request.getTenureMonths());
			
			LoanApplyResponseDTO response= new LoanApplyResponseDTO();
			response.setLoanId(loanapplication.getLoanid());
			response.setLoanammount(loanapplication.getLoanAmmount());
			response.setStatus(loanapplication.getStatus());
			response.setTenureMonth(loanapplication.getTanureMonths());
			
			return response;
		
		}
		
	@PostMapping("/approve/{loanId}")
		public LoanDetails approveLoan(@PathVariable Long loanId) {
			return loanservice.approveLoan(loanId);
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}
