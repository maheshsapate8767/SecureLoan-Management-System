package com.toc.services;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.toc.entitys.EmiShedule;
import com.toc.entitys.Payment;
import com.toc.repository.EmiShedulerRepository;
import com.toc.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {
	
	@Autowired
	private PaymentRepository paymentrepository;
	@Autowired
	private EmiShedulerRepository emishedulerrepo;
	
	@Autowired
	private TransactionService transactionservice;
	
	public Payment payEmi(Long customerId,	Long id, double ammount , String paymetMode) {
		
		EmiShedule emi=	emishedulerrepo.findById(id).orElseThrow();
		
		Long emicustomerid=emi.getLoanDetails()
				.getLoanApplication()
				.getCustomer()
				.getCustomerid();
		
		 if (!emicustomerid.equals(customerId)) {
		        throw new RuntimeException("EMI does not belong to this customer");
		    }
		
		if(emi.isPaid()) {
			throw new RuntimeException("EMI  ALREADY PAID");
		}
		emi.setPaid(true);
		emishedulerrepo.save(emi);
		
		Payment payment = new Payment();
		payment.setPaidamount(ammount);
		payment.setPaymentMode(paymetMode);
		payment.setPaymetDate(LocalDate.now());
		payment.setStatus("Success");
		payment.setLoanDetails(emi.getLoanDetails());
		
		Payment savepayment=paymentrepository.save(payment);
		
		transactionservice.createTransaction(savepayment);
		
		return savepayment ;
	}

}
