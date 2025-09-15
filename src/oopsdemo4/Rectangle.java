package oopsdemo4;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :9:57:31 AM
* project :CoreJava
*/

public class Rectangle implements Shape{

	private double width;
	private double height;
	public Rectangle(double width, double height) {
		this.width = width;
		this.height = height;
	}
	@Override
	public void draw() {
		System.out.println("Drawing rectangle");
	}
	@Override
	

public double getArea() {
	
	return this.height *this.width;
}

	
}
