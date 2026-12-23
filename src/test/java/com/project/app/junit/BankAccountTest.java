package com.project.app.junit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.atMostOnce;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.project.app.dao.BankAccountDAO;
import com.project.app.model.BankAccount;
import com.project.app.service.impl.BankAccountServiceImpl;

@ExtendWith(MockitoExtension.class)
public class BankAccountTest {

	@Mock
	private BankAccountDAO bankAccountDAO;
	@InjectMocks
	private BankAccountServiceImpl bankAccountService;
	private static List<BankAccount> bankAccountList;
	private static List<String> stringList;
	
	@BeforeAll
	public static void setUp() {
		bankAccountList = new ArrayList<>();
		stringList = new ArrayList<>();
	}
	
	@BeforeEach
	public void init() {
		bankAccountList.clear();
		stringList.clear();
	}
	
	@Test
	public void testAllBankAccounts() {
		bankAccountList.add(new BankAccount(1, "alex.adams", "Alex", "Adams", 29,
				"alexadams@gmail.com", "111 May St, New York City, NY, 11002", "Teacher", 60000));
		bankAccountList.add(new BankAccount(2, "beth.bell", "Beth", "Bell", 35,
				"bethbell@gmail.com", "123 Star St, Atlanta, GA, 33221", "Project Manager", 75000));
		when(bankAccountDAO.getAllBankAccounts()).thenReturn(bankAccountList);
		assertEquals(bankAccountList, bankAccountService.getAllBankAccounts());
	}
	
	@Test
	public void testAllBankAccountsSize() {
		bankAccountList.add(new BankAccount(1, "alex.adams", "Alex", "Adams", 29,
				"alexadams@gmail.com", "111 May St, New York City, NY, 11002", "Teacher", 60000));
		bankAccountList.add(new BankAccount(2, "beth.bell", "Beth", "Bell", 35,
				"bethbell@gmail.com", "123 Star St, Atlanta, GA, 33221", "Project Manager", 75000));
		when(bankAccountDAO.getAllBankAccounts()).thenReturn(bankAccountList);
		assertEquals(2, bankAccountService.getAllBankAccounts().size());
	}
	
	@Test
	public void testBankAccountById() {
		BankAccount bankAccount1 = new BankAccount(1, "alex.adams", "Alex", "Adams", 29,
				"alexadams@gmail.com", "111 May St, New York City, NY, 11002", "Teacher", 60000);
		BankAccount bankAccount2 = new BankAccount(2, "beth.bell", "Beth", "Bell", 35,
				"bethbell@gmail.com", "123 Star St, Atlanta, GA, 33221", "Project Manager", 75000);
		when(bankAccountDAO.getBankAccount(1)).thenReturn(bankAccount1);
		when(bankAccountDAO.getBankAccount(2)).thenReturn(bankAccount2);
		assertEquals(bankAccount1, bankAccountService.getBankAccount(1));
		assertEquals(bankAccount2, bankAccountService.getBankAccount(2));
	}
	
	@Test
	public void testBankAccountByIdAny() {
		BankAccount bankAccount = new BankAccount(1, "alex.adams", "Alex", "Adams", 29,
				"alexadams@gmail.com", "111 May St, New York City, NY, 11002", "Teacher", 60000);
		when(bankAccountDAO.getBankAccount(anyInt())).thenReturn(bankAccount);
		assertEquals(bankAccount, bankAccountService.getBankAccount(1));
		assertEquals(bankAccount, bankAccountService.getBankAccount(2));
	}
	
	@Test
	public void testAllUsernames() {
		stringList.add("alex.adams");
		stringList.add("beth.bell");
		when(bankAccountDAO.getAllUsernames()).thenReturn(stringList);
		assertEquals(stringList, bankAccountService.getAllUsernames());
	}
	
	@Test
	public void testUsernameById() {
		String username1 = "alex.adams";
		String username2 = "beth.bell";
		when(bankAccountDAO.getUsername(1)).thenReturn(username1);
		when(bankAccountDAO.getUsername(2)).thenReturn(username2);
		assertEquals(username1, bankAccountService.getUsername(1));
		assertEquals(username2, bankAccountService.getUsername(2));
	}
	
	@Test
	public void testUsernameByIdAny() {
		String username = "alex.adams";
		when(bankAccountDAO.getUsername(anyInt())).thenReturn(username);
		assertEquals(username, bankAccountService.getUsername(1));
		assertEquals(username, bankAccountService.getUsername(2));
	}
	
	@Test
	public void testFirstNameById() {
		String firstName1 = "Alex";
		String firstName2 = "Beth";
		when(bankAccountDAO.getFirstName(1)).thenReturn(firstName1);
		when(bankAccountDAO.getFirstName(2)).thenReturn(firstName2);
		assertEquals(firstName1, bankAccountService.getFirstName(1));
		assertEquals(firstName2, bankAccountService.getFirstName(2));
	}
	
	@Test
	public void testFirstNameByIdAny() {
		String firstName = "Alex";
		when(bankAccountDAO.getFirstName(anyInt())).thenReturn(firstName);
		assertEquals(firstName, bankAccountService.getFirstName(1));
		assertEquals(firstName, bankAccountService.getFirstName(2));
	}
	
	@Test
	public void testLastNameById() {
		String lastName1 = "Adams";
		String lastName2 = "Bell";
		when(bankAccountDAO.getLastName(1)).thenReturn(lastName1);
		when(bankAccountDAO.getLastName(2)).thenReturn(lastName2);
		assertEquals(lastName1, bankAccountService.getLastName(1));
		assertEquals(lastName2, bankAccountService.getLastName(2));
	}
	
	@Test
	public void testLastNameByIdAny() {
		String lastName = "Adams";
		when(bankAccountDAO.getLastName(anyInt())).thenReturn(lastName);
		assertEquals(lastName, bankAccountService.getLastName(1));
		assertEquals(lastName, bankAccountService.getLastName(2));
	}
	
	@Test
	public void testFullNameById() {
		String firstName1 = "Alex";
		String lastName1 = "Adams";
		String firstName2 = "Beth";
		String lastName2 = "Bell";
		when(bankAccountDAO.getFirstName(1)).thenReturn(firstName1);
		when(bankAccountDAO.getLastName(1)).thenReturn(lastName1);
		when(bankAccountDAO.getFirstName(2)).thenReturn(firstName2);
		when(bankAccountDAO.getLastName(2)).thenReturn(lastName2);
		assertEquals(firstName1 + " " + lastName1, bankAccountService.getFullName(1));
		assertEquals(firstName2 + " " + lastName2, bankAccountService.getFullName(2));
		verify(bankAccountDAO, atMostOnce()).getFirstName(1);
		verify(bankAccountDAO, atMostOnce()).getFirstName(2);
		verify(bankAccountDAO, atMostOnce()).getLastName(1);
		verify(bankAccountDAO, atMostOnce()).getLastName(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@Test
	public void testFullNameByIdAny() {
		String firstName = "Alex";
		String lastName = "Adams";
		when(bankAccountDAO.getFirstName(anyInt())).thenReturn(firstName);
		when(bankAccountDAO.getLastName(anyInt())).thenReturn(lastName);
		assertEquals(firstName + " " + lastName, bankAccountService.getFullName(1));
		assertEquals(firstName + " " + lastName, bankAccountService.getFullName(2));
		verify(bankAccountDAO, atMostOnce()).getFirstName(1);
		verify(bankAccountDAO, atMostOnce()).getFirstName(2);
		verify(bankAccountDAO, atMostOnce()).getLastName(1);
		verify(bankAccountDAO, atMostOnce()).getLastName(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@DisplayName("Test Full Name with a Null First Name Exception")
	@Test
	public void testFullNameFirstNameNullException() {
		String firstName = null;
		when(bankAccountDAO.getFirstName(1)).thenReturn(firstName);
		RuntimeException exception =
				assertThrowsExactly(RuntimeException.class,
						() -> { bankAccountService.getFullName(1); });
		assertEquals("First name is null.", exception.getMessage());
		verify(bankAccountDAO, atMostOnce()).getFirstName(1);
		verify(bankAccountDAO, never()).getLastName(1);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@DisplayName("Test Full Name with an Empty First Name Exception")
	@Test
	public void testFullNameFirstNameEmptyException() {
		String firstName = "";
		when(bankAccountDAO.getFirstName(1)).thenReturn(firstName);
		RuntimeException exception =
				assertThrowsExactly(RuntimeException.class,
						() -> { bankAccountService.getFullName(1); });
		assertEquals("First name is empty.", exception.getMessage());
		verify(bankAccountDAO, atMostOnce()).getFirstName(1);
		verify(bankAccountDAO, never()).getLastName(1);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@DisplayName("Test Full Name with a Null Last Name Exception")
	@Test
	public void testFullNameLastNameNullException() {
		String firstName = "Alex";
		String lastName = null;
		when(bankAccountDAO.getFirstName(1)).thenReturn(firstName);
		when(bankAccountDAO.getLastName(1)).thenReturn(lastName);
		RuntimeException exception =
				assertThrowsExactly(RuntimeException.class,
						() -> { bankAccountService.getFullName(1); });
		assertEquals("Last name is null.", exception.getMessage());
		verify(bankAccountDAO, atMostOnce()).getFirstName(1);
		verify(bankAccountDAO, atMostOnce()).getLastName(1);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@DisplayName("Test Full Name with an Empty Last Name Exception")
	@Test
	public void testFullNameLastNameEmptyException() {
		String firstName = "Alex";
		String lastName = "";
		when(bankAccountDAO.getFirstName(1)).thenReturn(firstName);
		when(bankAccountDAO.getLastName(1)).thenReturn(lastName);
		RuntimeException exception =
				assertThrowsExactly(RuntimeException.class,
						() -> { bankAccountService.getFullName(1); });
		assertEquals("Last name is empty.", exception.getMessage());
		verify(bankAccountDAO, atMostOnce()).getFirstName(1);
		verify(bankAccountDAO, atMostOnce()).getLastName(1);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@Test
	public void testAddressById() {
		String address1 = "111 May St, New York City, NY, 11002";
		String address2 = "123 Star St, Atlanta, GA, 33221";
		when(bankAccountDAO.getAddress(1)).thenReturn(address1);
		when(bankAccountDAO.getAddress(2)).thenReturn(address2);
		assertEquals(address1, bankAccountService.getAddress(1));
		assertEquals(address2, bankAccountService.getAddress(2));
	}
	
	@Test
	public void testAddressByIdAny() {
		String address = "111 May St, New York City, NY, 11002";
		when(bankAccountDAO.getAddress(anyInt())).thenReturn(address);
		assertEquals(address, bankAccountService.getAddress(1));
		assertEquals(address, bankAccountService.getAddress(2));
	}
	
	@Test
	public void testStreetById() {
		String street1 = "111 May St";
		String address1 = street1 + ", New York City, NY, 11002";
		String street2 = "123 Star St";
		String address2 = street2 + ", Atlanta, GA, 33221";
		when(bankAccountDAO.getAddress(1)).thenReturn(address1);
		when(bankAccountDAO.getAddress(2)).thenReturn(address2);
		assertEquals(street1, bankAccountService.getStreet(1));
		assertEquals(street2, bankAccountService.getStreet(2));
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verify(bankAccountDAO, atMostOnce()).getAddress(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@Test
	public void testStreetByIdAny() {
		String street = "111 May St";
		String address = street + ", New York City, NY, 11002";
		when(bankAccountDAO.getAddress(anyInt())).thenReturn(address);
		assertEquals(street, bankAccountService.getStreet(1));
		assertEquals(street, bankAccountService.getStreet(2));
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verify(bankAccountDAO, atMostOnce()).getAddress(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@DisplayName("Test Street with a Null Address Exception")
	@Test
	public void testStreetNullException() {
		String address = null;
		when(bankAccountDAO.getAddress(1)).thenReturn(address);
		RuntimeException exception =
				assertThrowsExactly(RuntimeException.class,
						() -> { bankAccountService.getStreet(1); });
		assertEquals("Address is null.", exception.getMessage());
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@DisplayName("Test Street with an Empty Address Exception")
	@Test
	public void testStreetEmptyException() {
		String address = "";
		when(bankAccountDAO.getAddress(1)).thenReturn(address);
		RuntimeException exception =
				assertThrowsExactly(RuntimeException.class,
						() -> { bankAccountService.getStreet(1); });
		assertEquals("Address is empty.", exception.getMessage());
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@DisplayName("Test Street with Invalid Address Exception")
	@Test
	public void testStreetInvalidException() {
		String address = "111 May St, New York City, 11002";
		when(bankAccountDAO.getAddress(1)).thenReturn(address);
		RuntimeException exception =
				assertThrowsExactly(RuntimeException.class,
						() -> { bankAccountService.getStreet(1); });
		assertEquals("Address requires street, city, state, and zip code.",
				exception.getMessage());
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@Test
	public void testCityById() {
		String city1 = "New York City";
		String address1 = "111 May St, " + city1 + ", NY, 11002";
		String city2 = "Atlanta";
		String address2 = "123 Star St, " + city2 + ", GA, 33221";
		when(bankAccountDAO.getAddress(1)).thenReturn(address1);
		when(bankAccountDAO.getAddress(2)).thenReturn(address2);
		assertEquals(city1, bankAccountService.getCity(1));
		assertEquals(city2, bankAccountService.getCity(2));
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verify(bankAccountDAO, atMostOnce()).getAddress(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@Test
	public void testCityByIdAny() {
		String city = "New York City";
		String address = "111 May St, " + city + ", NY, 11002";
		when(bankAccountDAO.getAddress(anyInt())).thenReturn(address);
		assertEquals(city, bankAccountService.getCity(1));
		assertEquals(city, bankAccountService.getCity(2));
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verify(bankAccountDAO, atMostOnce()).getAddress(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@Test
	public void testStateById() {
		String state1 = "NY";
		String address1 = "111 May St, New York City, " + state1 + ", 11002";
		String state2 = "GA";
		String address2 = "123 Star St, Atlanta, " + state2 + ", 33221";
		when(bankAccountDAO.getAddress(1)).thenReturn(address1);
		when(bankAccountDAO.getAddress(2)).thenReturn(address2);
		assertEquals(state1, bankAccountService.getState(1));
		assertEquals(state2, bankAccountService.getState(2));
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verify(bankAccountDAO, atMostOnce()).getAddress(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@Test
	public void testStateByIdAny() {
		String state = "NY";
		String address = "111 May St, New York City, " + state + ", 11002";
		when(bankAccountDAO.getAddress(anyInt())).thenReturn(address);
		assertEquals(state, bankAccountService.getState(1));
		assertEquals(state, bankAccountService.getState(2));
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verify(bankAccountDAO, atMostOnce()).getAddress(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@Test
	public void testZipCodeById() {
		String zipCode1 = "11002";
		String address1 = "111 May St, New York City, NY, " + zipCode1;
		String zipCode2 = "33221";
		String address2 = "123 Star St, Atlanta, GA, " + zipCode2;
		when(bankAccountDAO.getAddress(1)).thenReturn(address1);
		when(bankAccountDAO.getAddress(2)).thenReturn(address2);
		assertEquals(zipCode1, bankAccountService.getZipCode(1));
		assertEquals(zipCode2, bankAccountService.getZipCode(2));
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verify(bankAccountDAO, atMostOnce()).getAddress(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
	
	@Test
	public void testZipCodeByIdAny() {
		String zipCode = "11002";
		String address = "111 May St, New York City, NY, " + zipCode;
		when(bankAccountDAO.getAddress(anyInt())).thenReturn(address);
		assertEquals(zipCode, bankAccountService.getZipCode(1));
		assertEquals(zipCode, bankAccountService.getZipCode(2));
		verify(bankAccountDAO, atMostOnce()).getAddress(1);
		verify(bankAccountDAO, atMostOnce()).getAddress(2);
		verifyNoMoreInteractions(bankAccountDAO);
	}
}
