/**
 * 
 */
package oopsdemo4;

/**
* Author :Riddhi.Shukla
* Date  :Sep 5, 2025
* Time    :12:53:18 PM
* project :CoreJava
*/

/**
 * 
 */
public class Marks extends Trainee {
	private double marks;

	public Marks(String name, String address, int number, double marks) {
		super(name, address, number);
		this.marks = marks;
	}

	@Override
	public double calculateMarks() {
		// TODO Auto-generated method stub
		
		System.out.println("Calculate Marks :");
		return (marks*2);
	}
	
}
