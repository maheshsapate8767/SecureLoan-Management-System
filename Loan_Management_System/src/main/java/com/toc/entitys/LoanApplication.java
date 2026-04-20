package com.toc.entitys;

import java.time.LocalDate;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoanApplication {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long loanid;
	private double LoanAmmount;
	private int tanureMonths;
	private double interestRate;
	
	@Enumerated(EnumType.STRING)
	private LoanStatus status; // APPLIED, APROVED , REJECTED 
	
	private LocalDate appliedDate;
	private String rejectionDate;
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	private Customer customer;

}
