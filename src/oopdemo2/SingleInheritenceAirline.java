/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :4:56:05 PM
* project :CoreJava
*/

/**
 * 
 */
public class SingleInheritenceAirline {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AirlineBooking booking1 = new AirlineBooking("jack", 32, "SDTGRSE");
		booking1.bookTicket();
		booking1.displayPassengerDetails();
		booking1.displayBookingDetails();
		AirlineBooking booking2 = new AirlineBooking("willy", 45, "AFGUBKIg");
		
		booking2.bookTicket();
		booking2.displayPassengerDetails();
		booking2.displayBookingDetails();
		

	}

}
