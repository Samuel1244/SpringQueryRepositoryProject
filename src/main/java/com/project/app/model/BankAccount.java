package com.project.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankAccount {

	@Id
	private int memberNumber;
	private String username;
	private String firstName;
	private String lastName;
	private int age;
	private String email;
	private String address;
	private String job;
	private int salary;
}
