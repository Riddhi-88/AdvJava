/**
 * 
 */
package oopsdemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 2, 2025
* Time    :4:26:53 PM
* project :CoreJava
*/


public class StudentTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Student s1= new Student();
         Student s2=new Student();
         
         s1.input();
         float tot1=s2.calculate();
         s2.display();
         System.out.println("Total Displayed from main:" +tot1);
  
	}

}
