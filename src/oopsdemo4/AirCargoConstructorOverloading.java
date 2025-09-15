/**
 * 
 */
package oopsdemo4;

/**
* Author :Riddhi.Shukla
* Date  :Sep 5, 2025
* Time    :4:15:11 PM
* project :CoreJava
*/


public class AirCargoConstructorOverloading {

	public static void main (String args[]) {
		// Using constructor 1
        CargoShippment shipment1 = new CargoShippment("CARGO101", "New York");

        // Using constructor 2
        CargoShippment shipment2 = new CargoShippment("CARGO102", "Alice", "Bob", 120.5);

        // Using constructor 3
        CargoShippment shipment3 = new CargoShippment("CARGO103", "Delta Logistics", "Tech Corp", 500.0, "London", "Electronics");

        // Display all shipments
        shipment1.showShipmentDetails();
        shipment2.showShipmentDetails();
        shipment3.showShipmentDetails();
	}
}
