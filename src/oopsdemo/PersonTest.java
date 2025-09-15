/**
 * 
 */
package oopsdemo;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :2:22:55 PM
* project :CoreJava
*/

public class PersonTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person objPerson1 = new Person();
		
		objPerson1.input();
		objPerson1.print();
		
		System.out.println();
		Person objPerson2= new Person("Mike",42);
		
		objPerson2.print();
		
		System.out.println("------------------");
		Person objPerson3 = new Person("Navin","chennai",45);
		 
		objPerson3.print();
		
		System.out.println("-------------");
		Scanner s = new Scanner(System.in);
		System.out.println("Enter your Name , Consistuency , Age :");
		String name= s.next();
		String c = s.next();
		int a=s.nextInt();
		
		Person objpPerson4 = new Person(name , c,a);
		objpPerson4.print();


	}

}
