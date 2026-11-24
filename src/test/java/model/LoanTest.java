package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utilities.GenderType;
import utilities.LoanStatus;

public class LoanTest {

	private Customer customer;
	private Book book;
	private Loan loan;

	@BeforeEach
	void setUp() {
		customer = new Customer("Mr", "John", "Smith", "Main Street 1",
				"0701234567", "john@example.com", 1, GenderType.MALE);
		book = new Book(1, "Learning Java", "", "", "", 0);
		loan = new Loan(1, customer, book);
	}

	@Test
	public void testDueDate() {
		assertNotNull(loan.getDueDate());
	}

	@Test
	void newLoanShouldBeCurrent() {
		assertEquals(LoanStatus.CURRENT, loan.getStatus());
	}

	@Test
	void endLoanShouldBeHistoric() {
		loan.endLoan();
		assertEquals(LoanStatus.HISTORIC, loan.getStatus());
	}
}
