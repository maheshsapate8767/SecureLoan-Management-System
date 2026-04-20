package com.toc.services;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.toc.entitys.Payment;
import com.toc.entitys.Transaction;
import com.toc.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionService {
	
	@Autowired
	private TransactionRepository transactionrepository;
	
	public Transaction createTransaction(Payment payment) {
		
		Transaction tr= new Transaction();
		tr.setTransactionRf(UUID.randomUUID().toString());
		tr.setAmount(payment.getPaidamount());
		tr.setStatus("Success");
		tr.setTransactionTime(LocalDateTime.now());
		tr.setPayment(payment);
		return transactionrepository.save(tr);
	}

}
