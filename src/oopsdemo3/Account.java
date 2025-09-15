/**
 * 
 */
package oopsdemo3;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :4:13:51 PM
* project :CoreJava
*/

/**
 * 
 */
public class Account {
	private String name;
	protected double balance;
	public Account(String name, double balance) {
		this.name = name;
		this.balance = balance;
	}
	public String getName() {
		return name;
	}
	public double getBalance() {
		return balance;
}
	final void deposite (double amt) {
		balance+=amt;
		System.out.println("Depositing :" +amt);
	}
	public void withdraw (double amt) {
		balance=amt;
		System.out.println("Withdrawing :" +amt);
	}
}