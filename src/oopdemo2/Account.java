/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :9:49:45 AM
* project :CoreJava
*  Multilevel Inheritance
	 base class for SavingsBank

*/


public class Account {
	

	int accNo;
		String name;
		public Account(int accNo, String name) {
			this.accNo = accNo;
			this.name = name;
		}
	  
		 void display()
		    {
		            System.out.println("**********Account Details**********"); // invoke super class method
		            System.out.println ("	Account no: "+accNo);
		            System.out.println ("name : "+name);
		    }
	  


}
