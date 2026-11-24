package model;

/**
 * A book that can be borrowed from a library.
 */
public class Book extends Material {

	private String author;
	private String isbn;
	private int noOfPages;

	/**
	 * Creates a new book.
	 *
	 * @param id        the unique id of the book
	 * @param title     the title of the book
	 * @param author    the author of the book
	 * @param isbn      the ISBN of the book
	 * @param branch    the library branch where the book is located
	 * @param noOfpages the number of pages in the book
	 */
	public Book(int id, String title, String author, String isbn, String branch, int noOfpages)
	{
		super(id,title,branch);
		this.author = author;
		this.isbn = isbn;
		this.noOfPages= noOfpages;
	}

	/**
	 * Returns the author of the book.
	 *
	 * @return the author
	 */
	public String getAuthor() {
		return author;
	}

	/**
	 * Returns the ISBN of the book.
	 *
	 * @return the ISBN
	 */
	public String getIsbn() {
		return isbn;
	}

	/**
	 * Sends the book for repair and prints a confirmation message.
	 */
	public void sendForRepair() {
		System.out.println("Book has been sent for repair");
	}

	/**
	 * Returns the loan period for a book in days.
	 *
	 * @return the loan period (21 days)
	 */
	@Override
	public int getLoanPeriod() {
		return 21;
	}

}