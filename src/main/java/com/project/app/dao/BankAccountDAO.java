package com.project.app.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.project.app.model.BankAccount;

public interface BankAccountDAO extends JpaRepository<BankAccount, Integer> {
	
	@Query("select b from BankAccount b")
	public List<BankAccount> getAllBankAccounts();
	
	@Query("select b from BankAccount b where memberNumber = ?1")
	public BankAccount getBankAccount(int id);
	
	@NativeQuery("select username from bank_account")
	public List<String> getAllUsernames();
	
	@NativeQuery("select username from bank_account where member_number = ?1")
	public String getUsername(int id);
	
	@Query("select b.firstName from BankAccount b where memberNumber = :id")
	public String getFirstName(@Param("id")int id);
	
	@NativeQuery("select last_name from bank_account where member_number = :id")
	public String getLastName(@Param("id")int id);
	
	@NativeQuery("select address from bank_account where member_number = :id")
	public String getAddress(@Param("id")int id);

}
