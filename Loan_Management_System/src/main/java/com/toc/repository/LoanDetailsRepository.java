package com.toc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.toc.entitys.LoanDetails;

@Repository
public interface LoanDetailsRepository extends JpaRepository<LoanDetails, Long> {
	
	LoanDetails findByLoanApplication_Loanid(Long loanid);

}
