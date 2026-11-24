package model;


//import java.util.Date;
//import java.util.GregorianCalendar;

import java.time.LocalDate;
import utilities.LoanStatus;

/**
 * A loan of a book to a customer. A new loan is due 14 days after it
 * is created and starts with the status {@code CURRENT}.
 * Two loans are considered equal if they have the same ID.
 */
public class Loan {

  private int ID;
  private Customer customer;
  private Book book;
  //private Date startDate;
  private LocalDate dueDate;
  //private Date returnDate;
  private LoanStatus status;

  /**
   * Creates a new current loan that is due 14 days from today.
   *
   * @param iD       the id of the loan
   * @param customer the customer who borrows the book
   * @param book     the borrowed book
   */
  public Loan(int iD, Customer customer, Book book) {
    super();
    ID = iD;
    this.customer = customer;
    this.book = book;
    dueDate = LocalDate.now().plusDays(14);
    status = LoanStatus.CURRENT;
  }

  /**
   * Returns a text description of the loan with its id, the customer's
   * mailing name and the title of the book.
   *
   * @return the string representation of the loan
   */
  @Override
  public String toString() {
    return "Loan [ID=" + ID + ", customer=" + customer.getMailingName() + ", book=" + book.getTitle()
            + "]";
  }

  /**
   * Returns a hash code based on the loan id, consistent with
   * {@link #equals(Object)}.
   *
   * @return the hash code
   */
  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ID;
    return result;
  }

  /**
   * Compares this loan with another object. Two loans are equal if they
   * are of the same class and have the same id.
   *
   * @param obj the object to compare with
   * @return {@code true} if the objects are equal, otherwise {@code false}
   */
  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    Loan other = (Loan) obj;
    if (ID != other.ID)
      return false;
    return true;
  }

  /**
   * Returns the customer who borrowed the book.
   *
   * @return the customer
   */
  public Customer getCustomer() {
    return customer;
  }

  /**
   * Returns the borrowed book.
   *
   * @return the book
   */
  public Book getBook() {
    return book;
  }

  /**
   * Returns the date when the book must be returned.
   *
   * @return the due date
   */
  public LocalDate getDueDate() {
    return dueDate;
  }

  /**
   * Returns the status of the loan.
   *
   * @return {@code CURRENT} if the loan is active, {@code HISTORIC} if it has ended
   */
  public LoanStatus getStatus() {
    return status;
  }

  /**
   * Ends the loan by setting its status to {@code HISTORIC}.
   */
  public void endLoan() {
    //returnDate = new Date();
    status = LoanStatus.HISTORIC;
  }

}