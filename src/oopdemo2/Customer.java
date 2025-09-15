/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :10:47:36 AM
* project :CoreJava
*/

/**
 * 
 */
public class Customer {
	

private String name;
    private String email;
	public Customer(String name, String email) {
		this.name = name;
		this.email = email;
	}
    
    

    public void display(){
       System.out.println("********** Customer Details ************");
       System.out.println("Customer Name    : "+name);
       System.out.println("Email            : "+email);
   }

}
