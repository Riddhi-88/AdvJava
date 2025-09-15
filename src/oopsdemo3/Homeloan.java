/**
 * 
 */
package oopsdemo3;

/**
* Author :Riddhi.Shukla
* Date  :Sep 5, 2025
* Time    :12:08:10 PM
* project :CoreJava
*/

public class Homeloan {
	
	private String customerName;
    private double loanAmount;
    private final double PROCESSING_FEE;  // final variable (unique per customer, must be initialized once)

    



 public Homeloan(String customerName, double loanAmount, double pROCESSING_FEE) {
		this.customerName = customerName;
		this.loanAmount = loanAmount;
		PROCESSING_FEE = pROCESSING_FEE;
	}





 public void showLoanDetails() {
        System.out.println("Customer: " + customerName);
        System.out.println("Loan Amount: " + loanAmount);
        System.out.println("Processing Fee: " + PROCESSING_FEE);
    }

}
