package com.toc.DTO;

import lombok.Data;

@Data
public class CustomerRequestDTO {

	private String fullname;
	private String email;
	private String mobail;
	private double income;
	private String panNumber;
	private int creditScore;
	private String employmenttype;
	//private long userId;
}
