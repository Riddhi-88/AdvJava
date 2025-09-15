/**
 * 
 */
package oopsdemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :12:23:43 PM
* project :CoreJava
* 
* Program to add 2 complex numbers- Real & Imaginary part
*/


public class Complex {
	

	private double real;
    private double imaginary;


	public Complex(double real, double imaginary) {
	this.real = real;
	this.imaginary = imaginary;
	
}
	
	public void add(Complex obj)
	{
		this.real+=obj.real;
		this.imaginary+=obj.imaginary;
		
	}
	  
    public void display()
	{
		System.out.println("r"+this.real+" + i"+this.imaginary);
	}
	

    

}
