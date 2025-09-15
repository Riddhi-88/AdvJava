/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :3:01:26 PM
* project :CoreJava

*/

/**
 * 
 */
public class Factorial {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num, fact=1;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter a Number : ");
        num=scanner.nextInt();
        scanner.close();

        for (int i = 1; i <=num; i++) {
           fact*=i;
        }
        System.out.println("The Factorial of "+num+" is: "+fact);
	}

}
