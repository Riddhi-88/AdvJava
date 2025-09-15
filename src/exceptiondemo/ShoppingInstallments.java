package exceptiondemo;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :3:09:12 PM
* project :CoreJava
*/

public class ShoppingInstallments {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Scanner sc = new Scanner(System.in);

	        try {
	            System.out.println("Enter bill amount");
	            long billAmount = sc.nextLong();

	            System.out.println("Enter Number of Installments: ");
	            int installmts = sc.nextInt();

	            // Risky operation: division
	            long  perInstallment = billAmount / installmts;

	            
	        } 
	        catch (ArithmeticException e) {
	            // Handles divide by zero case
	            System.out.println("❌ Error: installment canot be zero");
	        } 
	        catch (InputMismatchException e) {
	            // Handles wrong input type case
	            System.out.println("❌ Error: Please enter only numeric values.");
	        } 
	        catch (Exception e) {
	            // Handles any other unknown exception
	            System.out.println("❌ Unexpected Error: " + e.getMessage());
	        } 
	        finally {
	            System.out.println("🔒 Transaction process completed. Thank you for shopping!");
	            sc.close();
	        }
	}
}