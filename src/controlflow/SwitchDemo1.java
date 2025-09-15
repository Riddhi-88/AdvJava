/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :12:04:38 PM
* project :CoreJava

*/

/**
 * 
 */
public class SwitchDemo1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int day;
	        Scanner scanner=new Scanner(System.in);

	        System.out.println("Enter Day Value (1-7) :");
	        day=scanner.nextInt();

	        switch (day){
	            case 1:
	                System.out.println("Sunday");
	                break;
	            case 2:
	                System.out.println("Monday");
	                break;
	            case 3:
	                System.out.println("Tuesday");
	                break;
	            case 4:
	                System.out.println("Wednesday");
	                break;
	            case 5:
	                System.out.println("Thursday");
	                break;
	            case 6:
	                System.out.println("Friday");
	                break;
	            case 7:
	                System.out.println("Saturday");
	                break;
	            default:
	                System.out.println("Invalid Day");
	                break;
	        }
	        scanner.close();
	}

}
