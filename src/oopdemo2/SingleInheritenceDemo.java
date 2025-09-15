/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :4:31:17 PM
* project :CoreJava
*/

/**
 * 
 */
public class SingleInheritenceDemo {

	public static void main(String[] args) {
		Devloper d1= new Devloper(101, "jack", "JDBC", "Santender Bank");
		Devloper d2 = new Devloper(105, "Roy", "Spring boot", "Virgin Atlantic");
		
		d1.display();
		d2.display();
		
		Employee e1=new Employee(106, "mike");
		e1.display();
				

	}

}
