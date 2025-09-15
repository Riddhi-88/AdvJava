/**
 * 
 */
package oopsdemo;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :12:58:06 PM
* project :CoreJava
*/

/**
 * 
 */
public class TimeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Time t1 =new Time(12, 45, 55);
		Time t2 = new Time(10,30,30);
		//Time t3= new Time (12,34,45);
		
		t1.display();
		//System.out.println("t1 is");
		t1.display();
		
		t1.add(t2);
		//System.out.println("t2 is");
		t1.display();
		
		
		//Time t4= new Time(0, 0, 0);

		//t2.add(t4);
		//System.out.println("addition of time is");
		//t2.display();
		
		

		
		
	}

}
