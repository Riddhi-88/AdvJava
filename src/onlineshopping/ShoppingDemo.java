package onlineshopping;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :12:09:38 PM
* project :CoreJava
*/
//Main Class
public class ShoppingDemo {
   public static void main(String[] args) {
       // Customer's Shopping Cart
       ShoppingCart cart = new ShoppingCart("Rohit");

       // Adding Products
       cart.addProduct(new Laptop("Dell XPS 15", 85000));
       cart.addProduct(new Mobile("iPhone 15", 120000));

       // Show cart
       cart.showCartDetails();

       // Apply discount
       double finalAmount = cart.applyDiscount(cart.getTotalAmount());

       // Make payment
       cart.payOnline(finalAmount);
       
       System.out.println("************");
       
       ShoppingCart cart2 = new ShoppingCart("nia");
       cart2.addProduct(new Laptop("hp XPS 15", 87800));
       cart2.addProduct(new Mobile("iPhone 15", 120000));
       
       cart2.showCartDetails();
       double finalAmount2 = cart2.applyDiscount(cart2.getTotalAmount());
       cart2.payOnline(finalAmount2);
       

       


       

   }
}