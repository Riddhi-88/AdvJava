/**
 * 
 */
package oopsdemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :9:49:37 AM
* project :CoreJava
*/

/**
 * 
 */
public class Book {

	private int bookId;
	private String bookName;
	private float price;
	private String Publisher ;
	
	
	 
	public int getBookId() {
		return bookId;
	}



	public void setBookId(int bookId) {
		this.bookId = bookId;
	}



	public String getBookName() {
		return bookName;
	}



	public void setBookName(String bookName) {
		this.bookName = bookName;
	}



	public float getPrice() {
		return price;
	}



	public void setPrice(float price) {
		this.price = price;
	}



	public String getPublisher() {
		return Publisher;
	}



	public void setPublisher(String publisher) {
		Publisher = publisher;
	}
	void display() {
		System.out.println("***********Welcome to Librry**********");
	}
	float discountPrice() {
		return((this.price)-(this.price*.10f));
	}



	
}
