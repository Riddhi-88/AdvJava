package collectiondemo.banking;

/**
* Author :Riddhi.Shukla
* Date  :Sep 8, 2025
* Time    :4:38:13 PM
* project :CoreJava
*/

public class BankingUtil {
	// Generic method to print any type of transaction
    public static <T> void printTransaction(T transaction) {
        System.out.println("Transaction: " + transaction);
    }


}
