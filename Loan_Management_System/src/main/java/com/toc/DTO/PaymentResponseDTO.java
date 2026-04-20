package com.toc.DTO;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PaymentResponseDTO {

	private long paymentId;
	private String status;
	private LocalDate paiDate;
}
