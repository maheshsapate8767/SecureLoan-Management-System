package com.toc.entitys;

import java.time.LocalDate;

import jakarta.persistence.Entity;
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
public class Payment {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	private double paidamount;
	private LocalDate paymetDate;
	private String paymentMode; // UPI, CARD , NET_BANKING
	private String status;
	
	@ManyToOne
	@JoinColumn(name="loan_Details_id")
	private LoanDetails loanDetails;
	
}
