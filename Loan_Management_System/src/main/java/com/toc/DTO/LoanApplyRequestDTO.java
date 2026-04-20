package com.toc.DTO;

import lombok.Data;

@Data
public class LoanApplyRequestDTO {

	private long customerId;
	private double loanammount;
	private int tenureMonths;
}
