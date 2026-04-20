package com.toc.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class CustomerResponseDTO {

	private  long customerId;
	private String fullname;
	private String email;
}
