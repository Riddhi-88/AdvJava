/**
 * 
 */
package oopsdemo;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :10:01:06 AM
* project :CoreJava
*/


public class BookTest {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book b1= new Book();
		b1.setBookId(101);
		b1.setBookName("Programming in c");
		b1.setPrice(500);
		b1.setPublisher("prime book");
		
		System.out.println("******* Book Details*********");
		b1.display();
		System.out.println(b1.getBookId()+" " +b1.getBookName()+" "+b1.getPrice() +" " +b1.getPublisher());
		System.out.println("Discount price is" +b1.discountPrice());
		System.out.println(b1);

		

	
	Book b2= new Book();
	Scanner s = new Scanner(System.in);
	System.out.println("Enter book Id,Name,Price & Publisher");
	b2.setBookId(s.nextInt());
	s.nextLine();
	b2.setBookName(s.nextLine());
	b2.setPrice(s.nextFloat());
	s.nextLine();
	b2.setPublisher(s.nextLine());
	s.close();
	
	b2.display();
	System.out.println("********book details***********");
	System.out.println("bOOK ID                :" +b2.getBookId());
	System.out.println("Book Name               :" +b2.getBookName());
	System.out.println("Book Price               :"+ b2.getPrice());
	System.out.println("Book Publisher            :"+b2.getPublisher());
	System.out.println("Discounted Price           :"+b2.discountPrice());
	
	System.out.println(b2);
	

}
}
