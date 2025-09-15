package onlineshopping;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :12:02:36 PM
* project :CoreJava
*/
class Laptop extends Product {
    public Laptop(String productName, double price) {
        super(productName, price);
    }

    @Override
    public void showProductDetails() {
        System.out.println("Laptop: " + productName + " | Price: ₹" + price);
    }
}