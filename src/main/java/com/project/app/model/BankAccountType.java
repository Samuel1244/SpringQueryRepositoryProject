package com.project.app.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankAccountType {

	@Id
	private int accountNumber;
	private int memberNumber;
	private String type;
	private double balance;
	private double interestRate;
	private Date startDate;
	private int periodNumber;
	private String periodType;
}
