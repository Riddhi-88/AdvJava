/**
 * 
 */
package oopsdemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :10:46:52 AM
* project :CoreJava
*/

public class Bicycle {

	int gear ;
	void applyBrake()
	{
		System.out.println("Applyin Brakes.......");
	}
	
	
public void startCycling() {
	gear= gear+1;
	System.out.println("Cycling in gear no :" +gear);
	
}       
     
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bicycle sportsBicycle = new Bicycle();
		
		sportsBicycle.startCycling();
		sportsBicycle.startCycling();
		sportsBicycle.startCycling();
		
		
		

	}

}
