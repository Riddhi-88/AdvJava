/**
 * 
 */
package oopsdemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :12:15:00 PM
* project :CoreJava
*/

/**
 * 
 */
public class CandidateTest {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Candidate cd1 = new Candidate(101,"jack", 5000.00f);
		
		Candidate cd2 = new Candidate(102,"john", 6000.00f);
		
		cd1.calculateDA();
		cd1.display();
		
		cd2.calculateDA();
		cd2.display();
		

	}

}
