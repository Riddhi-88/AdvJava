package oopsdemo4;

import oopsdemo4.Flight.Payment;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :10:22:13 AM
* project :CoreJava
*/

public class CreditCardPayment implements Payment{
	
	private String transactionId;
    private boolean paymentSuccess;
    
    //random() is a static method of Math class which is used to 
    //generate a random number between 0.0 and 1.0.
   
	public CreditCardPayment() {
		this.transactionId = "TXN" + (int)(Math.random() * 1000000);

	}

	@Override
	public void processPayment(double amount) {

		  
		  System.out.println("\nProcessing payment of $" + amount + " via Credit Card");
		        // Simulate payment processing
		        paymentSuccess = Math.random() > 0.1; // 90% success rate for demo
		        System.out.println("Transaction ID: " + transactionId);
		        System.out.println("Status: " + (paymentSuccess ? "Success" : "Failed"));
		
		
	}

	@Override
	public boolean isPaymentSuccessful() {
		
		return false;
	}

	@Override
	public String getTransactionId() {
		
		return null;
	}

}
