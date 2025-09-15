/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :10:59:31 AM
* project :CoreJava
*/

/**
 * 
 */
public class HirericalDemo2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		RegisteredCustomer regCust=new RegisteredCustomer("Mike Doe","doe@test.com",988910, args, 0);
        GuestCustomer gCust=new GuestCustomer("Jane Smith","jane@test.com");

        System.out.println("******** StopShop Shopping Portal **********");
        System.out.println(" --- Registered Customer Details ---");
        regCust.displayCustomerInfo();
        regCust.addToCart("Lenova Laptop");
        regCust.addToCart("Samsung S24 CellPhone");
        regCust.addToCart("Boat EarBuds");
        regCust.addToCart("Logitech Mouse");
        regCust.addToCart("HP PenDrive");
        System.out.println("\n --- Cart Details of Registered Customer ---");
        regCust.displayCart();

        System.out.println("\n ---Guest Customer Details ---");
        gCust.display();
        gCust.addToCart("PocoF5 Cellphone");
        gCust.addToCart("DELL LED Monitor");
        System.out.println("\n --- Cart Details of Guest Customer ---");
        gCust.displayCart();

	}

}
