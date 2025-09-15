/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :11:55:08 AM
* project :CoreJava
*/

/**
 * 
 */
public class AggregationDemo {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Address ad1= new Address("Bengaluru","Karnatka","India",567890);
		Address ad2= new Address("london","england","uk",9998780);
		
		Student s1=new Student(101, "jack", ad1);
		Student s2 = new Student(102, "jone", ad2);
		
		s1.display();
		s2.display();
		

	}

}
