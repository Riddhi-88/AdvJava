/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :10:10:16 AM
* project :CoreJava

*/

/**
 * 
 */
public class SingleDigit {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a;
		System.out.println("enter the number");
		Scanner sc =new Scanner(System.in);
		a=sc.nextInt();
		if(a >-10 && a<10) {
			System.out.println("the number is single digit");
		}
		else {
			System.out.println("the number is not a single digit");
		}
		sc.close();
	}

}
