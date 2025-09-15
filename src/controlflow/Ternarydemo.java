/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :11:46:34 AM
* project :CoreJava

*/

/**
 * 
 */

public class Ternarydemo {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a,b,max;
		System.out.println("enter two numbers");
		Scanner sc =new Scanner(System.in);
		a=sc.nextInt();
		b=sc.nextInt();
		
		String msg =(a>b)? "A is gretest" : "B is greatest";
		System.out.println(msg);
		
		sc.close();
	}

}
