package model;

/**
 * A catalog that stores and searches a collection of up to 100 books.
 */
public class BookCatalog {

	private Book[] bookArray = new Book[100];
	private int nextPosition = 0;

	/**
	 * Returns the array containing the books in the catalog.
	 *
	 * @return the book array
	 */
	public Book[] getBookArray() {
		return bookArray;
	}

	/**
	 * Returns the number of books currently in the catalog.
	 *
	 * @return the number of books
	 */
	public int getNumberOfBooks() {
		return nextPosition;
	}

	/**
	 * Adds a new book to the catalog.
	 *
	 * @param newBook the book to add
	 */
	public void addBook(Book newBook) {
		bookArray[nextPosition] = newBook;
		nextPosition++;
	}

	/**
	 * Searches for a book by title, ignoring leading and trailing whitespace
	 * and case differences.
	 *
	 * @param title the title of the book to find
	 * @return the matching book
	 * @throws BookNotFoundException if no book with the given title exists in the catalog
	 */
	public Book findBook(String title) throws BookNotFoundException
	{
		title = title.trim();

		for (int counter = 0; counter < nextPosition; counter++) {
			if (bookArray[counter].getTitle().equalsIgnoreCase(title)) {
				return bookArray[counter];
			}
		}
		throw new BookNotFoundException();
	}

}