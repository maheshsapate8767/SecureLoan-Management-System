package com.toc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.toc.entitys.LoanApplication;
import com.toc.entitys.LoanStatus;

public interface LoanApplicatioRepository extends JpaRepository<LoanApplication, Long> {
	
	List<LoanApplication> findByStatus(LoanStatus status);
	
	//List<LoanApplication> findByLoanId(long loanid);

}
