package exceptiondemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 8, 2025
* Time    :9:46:50 AM
* project :CoreJava
*/

public class InsufficentFundException extends Exception {
	
	private static final long serialVersionUID = 1L;
	 private double amount;
	 public InsufficentFundException(double amount) {
		this.amount = amount;
	 }
	 public double getAmount() {
		 return amount;
	 }
	 

}
