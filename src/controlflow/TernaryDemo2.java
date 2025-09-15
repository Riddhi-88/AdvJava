/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :11:52:45 AM
* project :CoreJava

*/

/**
 * 
 */
public class TernaryDemo2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		char myChar;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter a Character :");
        myChar=scanner.next().charAt(0); // Take Single character Input

        String output = (myChar >='a' && myChar <='z') ||  (myChar >='A' && myChar <='Z')? myChar+" is an alphabet" :myChar+"is not an alphabet";
        System.out.println(output);
        scanner.close();
	}

}
