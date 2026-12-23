package com.project.app.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.app.dao.BankAccountDAO;
import com.project.app.model.BankAccount;
import com.project.app.service.BankAccountService;

@Service
public class BankAccountServiceImpl implements BankAccountService {

	@Autowired
	private BankAccountDAO bankAccountDAO;

	@Override
	public List<BankAccount> getAllBankAccounts() {
		return bankAccountDAO.getAllBankAccounts();
	}

	@Override
	public BankAccount getBankAccount(int id) {
		return bankAccountDAO.getBankAccount(id);
	}
	
	@Override
	public List<String> getAllUsernames() {
		return bankAccountDAO.getAllUsernames();
	}

	@Override
	public String getUsername(int id) {
		return bankAccountDAO.getUsername(id);
	}

	@Override
	public String getFirstName(int id) {
		return bankAccountDAO.getFirstName(id);
	}

	@Override
	public String getLastName(int id) {
		return bankAccountDAO.getLastName(id);
	}
	
	@Override
	public String getFullName(int id) {
		String firstName = getFirstName(id);
		if(firstName == null) {
			throw new RuntimeException("First name is null.");
		}else if(firstName.trim().length()==0) {
			throw new RuntimeException("First name is empty.");
		}
		String lastName = getLastName(id);
		if(lastName == null) {
			throw new RuntimeException("Last name is null.");
		}else if(lastName.trim().length()==0) {
			throw new RuntimeException("Last name is empty.");
		}
		return firstName.trim() + " " + lastName.trim();
	}

	@Override
	public String getAddress(int id) {
		return bankAccountDAO.getAddress(id);
	}

	@Override
	public String getStreet(int id) {
		return splitAddress(id)[0].trim();
	}
	
	@Override
	public String getCity(int id) {
		return splitAddress(id)[1].trim();
	}
	
	@Override
	public String getState(int id) {
		return splitAddress(id)[2].trim();
	}
	
	@Override
	public String getZipCode(int id) {
		return splitAddress(id)[3].trim();
	}
	
	private String[] splitAddress(int id) {
		String address = getAddress(id);
		if(address == null) {
			throw new RuntimeException("Address is null.");
		}else if(address.trim().length()==0) {
			throw new RuntimeException("Address is empty.");
		}
		String[] split = address.split(",");
		if(split.length != 4) {
			throw new RuntimeException("Address requires street, city, state, and zip code.");
		}
		return split;
	}
}
