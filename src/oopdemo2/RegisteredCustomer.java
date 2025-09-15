/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :10:48:56 AM
* project :CoreJava
*/

/**
 * 
 */
public class RegisteredCustomer extends Customer{
	
	private  int customerId;
    private String[] cart;
    private int cartSize;
	public RegisteredCustomer(String name, String email, int customerId, String[] cart, int cartSize) {
		super(name, email);
		this.customerId = customerId;
		this.cart = new String[20]; // Registerd customer can add 20 customerin a cart
		this.cartSize = 0;
	}
    
	  public void displayCustomerInfo() {
	        System.out.println("Customer ID: " + customerId);
	        super.display();
	    }

	    public void addToCart(String item) {
	        if (cartSize < cart.length) {
	            cart[cartSize] = item;
	            cartSize++;
	            System.out.println(item + " added to cart.");
	        } else {
	            System.out.println("Cart is full. Cannot add more items.");
	        }
	    }

	    public void displayCart() {
	        System.out.println("Items in Cart:");
	        for (int i = 0; i < cartSize; i++) {
	            System.out.println(cart[i]);
	        }
	    }

}
