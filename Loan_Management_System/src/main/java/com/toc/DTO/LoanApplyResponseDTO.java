package com.toc.DTO;

import com.toc.entitys.LoanStatus;

import lombok.Data;

@Data
public class LoanApplyResponseDTO {

	private long loanId;
	private double loanammount;
	private int tenureMonth;
	private LoanStatus status;
}
