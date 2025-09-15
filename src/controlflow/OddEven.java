/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :10:05:17 AM
* project :CoreJava

*/

/**
 * 
 */
public class OddEven {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a;
		System.out.println("enter the number");
		Scanner sc =new Scanner(System.in);
		a=sc.nextInt();
		
		if(a% 2==0) {
			System.out.println("the nmber is even");
	
		}
		else {
			System.out.println("the number is odd");
		}
		sc.close();
	}

}
