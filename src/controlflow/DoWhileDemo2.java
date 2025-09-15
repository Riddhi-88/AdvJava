/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :2:23:21 PM
* project :CoreJava

*/

/**
 * 
 */
public class DoWhileDemo2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
int i=20;
do {
	System.out.print(i+"\t");
	i=i+1;
}while (i<=50);
System.out.println("************* Guess Name *********");
String guess;
Scanner sc= new Scanner(System.in);
 guess=sc.next();
	
	while (!"james".equals(guess));
	
	System.out.println("Congrats correct guess" +guess);
	sc.close();
}
}