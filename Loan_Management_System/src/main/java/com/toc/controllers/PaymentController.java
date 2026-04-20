package com.toc.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.toc.DTO.PaymentRequestDTO;
import com.toc.DTO.PaymentResponseDTO;
import com.toc.entitys.Payment;
import com.toc.entitys.Transaction;
import com.toc.services.PaymentService;
import com.toc.services.TransactionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {
	
	@Autowired
	private PaymentService paymentservice;
	
	@Autowired
	private TransactionService transactionservice;
	
	@PostMapping("/emi/pay")
//	public Transaction payEmi(@RequestParam Long emiId,@RequestParam double amount,@RequestParam String paymentmodel) {
//		
//		Payment payment=	paymentservice.payEmi(emiId, amount, paymentmodel);
//		return transactionservice.createTransaction(payment);
//	}
	
	public PaymentResponseDTO payEmi(@RequestBody PaymentRequestDTO request) {
		
		Payment payment = paymentservice.payEmi(
				request.getCustomerId(),
				request.getEmiId(),
				request.getAmmount(),
				request.getPaymentMode());
		
		PaymentResponseDTO response = new PaymentResponseDTO();
		response.setPaymentId(payment.getId());
		response.setStatus(payment.getStatus());
		response.setPaiDate(payment.getPaymetDate());
		return response;
		
		
	}

}
