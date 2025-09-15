package exceptiondemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 8, 2025
* Time    :9:51:43 AM
* project :CoreJava
*/

public class CheckingAccount {
	
	private double balance;
    private int number;
    
    public CheckingAccount(int number) {
		this.number = number;
	}

	public double getBalance() {
		return balance;
	}

	public int getNumber() {
		return number;
	}
	 
	  
    public void deposit(double amount) {
       balance += amount;
   }
	// method may throw user defined exception - InSufficientFundsException
    public void withdraw(double amount) throws InsufficentFundException {
        if(amount <= balance) {
            balance -= amount;
        }else {
            double needs = amount - balance;
            throw new InsufficentFundException(needs);
        }
    }

}
