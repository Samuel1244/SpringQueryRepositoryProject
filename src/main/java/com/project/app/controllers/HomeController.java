package com.project.app.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.project.app.model.BankAccount;
import com.project.app.service.BankAccountService;

@Controller
public class HomeController {

	@Autowired
	private BankAccountService bankAccountService;
	
	@GetMapping("/")
	public String home(Model model) {
		List<BankAccount> bankAccountList = bankAccountService.getAllBankAccounts();
		model.addAttribute("bankAccountList", bankAccountList);
		int i1 = 10000001;
		System.out.println("Int value: " + i1);
		long i2 = 10000001L;
		System.out.println("Long value: " + i2);
		BankAccount bankAccount = bankAccountService.getBankAccount(1);
		model.addAttribute("bankAccount", bankAccount);
		List<String> usernameList= bankAccountService.getAllUsernames();
		model.addAttribute("usernameList", usernameList);
		String username = bankAccountService.getUsername(1);
		model.addAttribute("username", username);
		String firstName = bankAccountService.getFirstName(1);
		model.addAttribute("firstName", firstName);
		String lastName = bankAccountService.getLastName(1);
		model.addAttribute("lastName", lastName);
		String fullName = bankAccountService.getFullName(1);
		model.addAttribute("fullName", fullName);
		String address = bankAccountService.getAddress(1);
		model.addAttribute("address", address);
		String street = bankAccountService.getStreet(1);
		model.addAttribute("street", street);
		String city = bankAccountService.getCity(1);
		model.addAttribute("city", city);
		String state = bankAccountService.getState(1);
		model.addAttribute("state", state);
		String zipCode = bankAccountService.getZipCode(1);
		model.addAttribute("zipCode", zipCode);
		return "index";
	}
}
