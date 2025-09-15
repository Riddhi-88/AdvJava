/**
 * 
 */
package oopsdemo;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
* Date  :Sep 2, 2025
* Time    :4:12:33 PM
* project :CoreJava
*/

/**
 * 
 */
public class Student {

	private int rollNumber;
	private String name,course;
	private float m1,m2,m3,total;

	Scanner s = new Scanner(System.in);
	// instance method/ behavior / functions
	
	//  JVM will invoke default constructor for initialization of object
	
	public void input() {
		System.out.println("Enter RollNumber , Name , Course:");
		rollNumber = s.nextInt();
		name=s.next();
		course=s.next();
		
		System.out.println("Enter Marks of 3 subject:");
		m1=s.nextFloat();
		m2=s.nextFloat();
		m3=s.nextFloat();
	}
	public float calculate() {
		total=m1+m2+m3;
		return total;
	}
	public void display() {
		System.out.println("******** Student Details**********");
		System.out.println("roll no        "+rollNumber);
		System.out.println("name is       "+name);
		System.out.println("course is     "+course);
		
	}
	
}
