package com.toc.entitys;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoanDetails {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long loanid;
	private double approvedammount;
	private double emiammount;
	private int tenureMonths;
	private double intrestRate;
	
	private LocalDate startDate;
	private LocalDate endDate;
	
	@OneToOne
	@JoinColumn(name="loan_application_id")
	private LoanApplication loanApplication;
}
