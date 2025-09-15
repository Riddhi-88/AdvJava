/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :12:40:05 PM
* project :CoreJava

*/

/**
 * 
 */
public class SumOfSeries {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i=1,n,sum=0;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter Value of N : ");
        n=scanner.nextInt();
        scanner.close();
        
       while (i<=n) {
    	   sum= sum+i;
    	   i=i+1;
		}
       System.out.println("the sum of series of " +n+" : is :" +sum);
	}

}
