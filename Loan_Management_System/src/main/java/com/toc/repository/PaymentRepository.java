package com.toc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.toc.entitys.LoanDetails;
import com.toc.entitys.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>{

	List<Payment> findByLoanDetails(LoanDetails loanDetails);
}
