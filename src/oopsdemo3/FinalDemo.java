/**
 * 
 */
package oopsdemo3;

/**
* Author :Riddhi.Shukla
* Date  :Sep 5, 2025
* Time    :11:55:13 AM
* project :CoreJava
*/

/*
Final Variable - Variable’s content cannot be modified
Final Method - A final method cannot be overridden. 
Final Class - Cannot extend a Final class

*/

 final class Hello 
 {
	 final void display() {
		 System.out.println("This is final method");
	 }
 }
 
// class World extends Hello{
	// final void display() {
		// System.out.println("Tis is fianal method");
	 //}
// }
public class FinalDemo {

	
	public static void main(String[] args) {

		
		final int AGE=20;
		final float PI = 3.146f;
	}

}
