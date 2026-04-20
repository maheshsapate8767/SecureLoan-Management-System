package com.toc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.toc.entitys.EmiShedule;
import com.toc.entitys.LoanDetails;

public interface EmiShedulerRepository  extends JpaRepository<EmiShedule, Long> {
	
	List<EmiShedule> findByloanDetails(LoanDetails loanDetails);
	
	List<EmiShedule> findByPaidFalse();

}
