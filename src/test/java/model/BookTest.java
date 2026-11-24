package model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class BookTest {

	//G
	@Test
	public void test2EqualBooks() {
		Book b1 = new Book(1, "Learning Java", "", "", "", 0);
		Book b2 = new Book(1, "Learning Java", "", "", "", 0);
		assertTrue(b1.equals(b2));
	}

	//G
	@Test
	public void test2NonEqualBooks() {
		Book b1 = new Book(1, "Learning Java", "", "", "", 0);
		Book b2 = new Book(2, "Clean Code", "", "", "", 0);
		assertFalse(b1.equals(b2));
	}

	//G
	@Test
	void booksWithSameIdAndTitleShouldBeEqual() {
		Book b1 = new Book(5, "Effective Java", "", "", "", 0);
		Book b2 = new Book(5, "Effective Java", "", "", "", 0);
		assertTrue(b1.equals(b2));
		assertTrue(b2.equals(b1));
	}

	//G
	@Test
	void booksWithDifferentIdsShouldNotBeEqual() {
		Book b1 = new Book(1, "Learning Java", "", "", "", 0);
		Book b2 = new Book(2, "Learning Java", "", "", "", 0);
		assertFalse(b1.equals(b2));
	}


	//G
	@Test
	void booksWithSameIdButDifferentTitlesShouldNotBeEqual() {
		Book b1 = new Book(1, "Learning Java", "", "", "", 0);
		Book b2 = new Book(1, "Clean Code", "", "", "", 0);
		assertFalse(b1.equals(b2));
	}
}
