package com.toc.entitys;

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
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long customerid;
	
	private String fullname;
	private String email;
	private String mobaile;
	private String panNumber;
	private double income;
	private int creditScore;
	private String employmenttype;
	
	@OneToOne
	@JoinColumn(name="user_id")
	private User user;
	
}
