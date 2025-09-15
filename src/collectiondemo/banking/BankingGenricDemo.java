package collectiondemo.banking;

/**
* Author :Riddhi.Shukla
* Date  :Sep 8, 2025
* Time    :4:40:54 PM
* project :CoreJava
*/

public class BankingGenricDemo {

	public static void main(String[] args) {
		
		BankAccount<Integer> savingsAcc = new BankAccount<>("jack", 45687);

		BankAccount<String> currentAcc = new BankAccount<>("Marry", "curr - 7898");

		BankAccount<Long> loanAcc = new BankAccount<>("jack", 456876789L);
		
		 System.out.println("=== Account Details ===");
	        savingsAcc.displayAccountInfo();
	        currentAcc.displayAccountInfo();
	        loanAcc.displayAccountInfo();

	        System.out.println("\n=== Transactions ===");
	        // Using Generic Method for different transaction types
	        BankingUtil.printTransaction("Deposit of $5000");
	        BankingUtil.printTransaction(2500.75);  // double amount
	        BankingUtil.printTransaction(12345);    // transaction ID
		
	}

}
