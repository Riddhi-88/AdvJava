/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :4:39:59 PM
* project :CoreJava
*/

/**
 * 
 */
public class Passenger {

	 
	 private String name;
		    private int age;
		    private String passportNumber;
			public Passenger(String name, int age, String passportNumber) {
				this.name = name;
				this.age = age;
				this.passportNumber = passportNumber;
			}

		       public void displayPassengerDetails() {
		        System.out.println("----- Passenger Details -----");
		        System.out.println("Name: " + name);
		        System.out.println("Age: " + age);
		        System.out.println("Passport Number: " + passportNumber);
		    }

}
