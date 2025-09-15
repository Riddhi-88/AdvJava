package exceptiondemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 8, 2025
* Time    :9:57:37 AM
* project :CoreJava
*/

public class UserDefinedExceptionDemo {

	public static void main(String[] args) {
		
		CheckingAccount ck1= new CheckingAccount(101);
		System.out.println("Depositing 5000$................");
		ck1.deposit(5000);
		
		try {
			System.out.println("Withdrawing 2000$............");
			ck1.withdraw(2000);
			
			System.out.println("Withdrawing 5000$............");
			ck1.withdraw(5000);
			
		}
		catch (InsufficentFundException e) {
			System.err.println(" sorry insufficient balance "+ck1.getBalance());
			e.printStackTrace();
		}

	}

}
