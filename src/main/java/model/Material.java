package model;
/**
 * Abstract base class for items that a library can lend out.
 * Two materials are considered equal if they have the same id and title.
 */
public abstract class Material {

	private int id;
	private String title;
	private String branch;
	private Customer borrower;

	/**
	 * Creates a new material.
	 *
	 * @param id     the unique id of the material
	 * @param title  the title of the material
	 * @param branch the library branch where the material is located
	 */
	public Material(int id, String title, String branch) {
		this.id = id;
		this.title = title;
		this.branch = branch;
	}

	/**
	 * Returns the title of the material.
	 *
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Returns the id of the material.
	 *
	 * @return the id
	 */
	public int getID() {
		return id;
	}

	/**
	 * Moves the material to another library branch.
	 *
	 * @param newBranch the name of the new branch
	 */
	public void relocate(String newBranch) {
		this.branch = newBranch;
	}

	/**
	 * Lends the material to a customer if it is not already lent out.
	 *
	 * @param customer the customer who wants to borrow the material
	 * @return {@code true} if the loan succeeded, {@code false} if the
	 *         material already has a borrower
	 */
	public boolean lend(Customer customer) {
		if (borrower == null) {
			borrower = customer;
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Returns the number of days this type of material can be borrowed.
	 * Must be overridden by subclasses.
	 *
	 * @return the loan period in days
	 */
	//must be overridden
	public abstract int getLoanPeriod();

	/**
	 * Returns the title of the material as its string representation.
	 *
	 * @return the title
	 */
	@Override
	public String toString() {
		return title;
	}

	/**
	 * Compares this material with another object. Two materials are equal
	 * if they are of the same class and have the same id and title.
	 *
	 * @param obj the object to compare with
	 * @return {@code true} if the objects are equal, otherwise {@code false}
	 */
	@Override
	public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}

		if (obj == null) {
			return false;
		}

		if (getClass() != obj.getClass()) {
			return false;
		}

		Material other = (Material) obj;

		return id == other.id && title.equals(other.title);
	}

}
