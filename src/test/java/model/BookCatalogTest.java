package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class BookCatalogTest {

	private BookCatalog bc;
	private Book book1;

	public BookCatalogTest() {
		bc = new BookCatalog();
		book1 = new Book(1,"Learning Java","","","",0);
		bc.addBook(book1);
	}

	//G
	@Test
	public void testAddABook() throws BookNotFoundException {
		Book book2 = new Book(2, "Clean Code", "", "", "", 0);
		bc.addBook(book2);
		assertEquals(book2, bc.findBook("Clean Code"));
	}

	//G
	@Test
	public void testFindBook() throws BookNotFoundException {
		assertEquals(book1, bc.findBook("Learning Java"));
	}

	//G
	@Test
	public void testFindBookIgnoringCase() throws BookNotFoundException {
		assertEquals(book1, bc.findBook("learning java"));
	}


	//G
	@Test
	public void testFindBookWithExtraSpaces() throws BookNotFoundException {
		assertEquals(book1, bc.findBook("  Learning Java  "));
	}

	//G
	@Test
	public void shouldThrowExceptionWhenCatalogIsEmpty() {
		BookCatalog emptyCatalog = new BookCatalog();
		assertThrows(BookNotFoundException.class,
				() -> emptyCatalog.findBook("Learning Java"));
	}

	//VG
	// This test should throw BookNotFoundException in order to pass.
	@Test
	public void testFindBookThatDoesntExist() throws BookNotFoundException {
		assertThrows(BookNotFoundException.class,
				() -> bc.findBook("Does Not Exist"));
	}


	//VG
	//Skriv ett parameteriserat test som verifierar att metoden findBook(String title)
	// hittar samma bok oavsett hur titeln skrivs med stora och små bokstäver.
	//Du kan testa med
	// "Learning Java"
	//"learning java"
	//"LEARNING JAVA"

	@ParameterizedTest
	@ValueSource(strings = {"Learning Java", "learning java", "LEARNING JAVA"})
	public void shouldFindBookRegardlessOfCase(String title) throws BookNotFoundException {
		assertEquals(book1, bc.findBook(title));
	}

}
