package com.toc.DTO;

import lombok.Data;

@Data
public class PaymentRequestDTO {
	
	private long customerId;
	private long emiId;
	private double ammount;
	private String paymentMode;
}
