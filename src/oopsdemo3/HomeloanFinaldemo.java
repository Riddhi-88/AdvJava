/**
 * 
 */
package oopsdemo3;

/**
* Author :Riddhi.Shukla
* Date  :Sep 5, 2025
* Time    :12:10:46 PM
* project :CoreJava
*/

/**
 * 
 */
public class HomeloanFinaldemo {

	public static void main(String[] args) {
		
		RBI rbi= new RBI();
		rbi.showRBIGuidelines();
		
		Homeloan loan1 = new Homeloan("jack", 6668880, 10000);
		Homeloan loan2 = new Homeloan("bob", 20000,6000000);
		
		loan1.showLoanDetails();
		System.out.println("------------------");
		loan2.showLoanDetails();

	}

}
