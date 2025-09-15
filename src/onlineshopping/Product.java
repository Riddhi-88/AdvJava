package onlineshopping;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :12:01:09 PM
* project :CoreJava
*/
	

	// Abstract Class - Product
	abstract class Product {
	    String productName;
	    double price;

	    public Product(String productName, double price) {
	        this.productName = productName;
	        this.price = price;
	    }

	    public abstract void showProductDetails();
	}



