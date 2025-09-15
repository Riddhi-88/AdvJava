/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :10:23:10 AM
* project :CoreJava

*/

/**
 * 
 */
public class Greatest3 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner=new Scanner(System.in);
        int num1, num2 , num3;

        System.out.println("Enter 3 Numbers :");
        num1=scanner.nextInt();
        num2=scanner.nextInt();
        num3=scanner.nextInt();
        
        if(num1>num2 && num1>num3) {
        	System.out.println(num1+" is greatest");
        }
        else if(num2> num3) {
        	System.out.println(num2+" is greatest");
        	
        }
        else if(num1 == num2 && num2 ==num3) {
        	System.out.println("all numbers are equal");
        }
        else {
        	System.out.println(num3+" is greatest");
        }
        scanner.close();
	}

}
