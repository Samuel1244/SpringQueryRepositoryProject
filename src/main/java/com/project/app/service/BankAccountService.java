package com.project.app.service;

import java.util.List;

import com.project.app.model.BankAccount;

public interface BankAccountService {
	
	public List<BankAccount> getAllBankAccounts();
	
	public BankAccount getBankAccount(int id);
	
	public List<String> getAllUsernames();
	
	public String getUsername(int id);
	
	public String getFirstName(int id);
	
	public String getLastName(int id);
	
	public String getFullName(int id);
	
	public String getAddress(int id);
	
	public String getStreet(int id);
	
	public String getCity(int id);
	
	public String getState(int id);
	
	public String getZipCode(int id);
}
