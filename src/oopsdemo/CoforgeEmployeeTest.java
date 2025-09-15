/**
 * 
 */
package oopsdemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 2, 2025
* Time    :4:42:55 PM
* project :CoreJava
*/

/**
 * 
 */
public class CoforgeEmployeeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee devloper=new Employee();
		Employee tester=new Employee();
		Employee sales=new Employee();
		System.out.println("************Coforgr Technologies******************");
// invoke Methods 
		devloper.inputEmployeeDetails();
		devloper.calculateNetSalary();
		devloper.displayEmployeeDetails();
		
		tester.inputEmployeeDetails();
		tester.calculateNetSalary();
		tester.displayEmployeeDetails();
		
		
	    sales.inputEmployeeDetails();
	    sales.calculateNetSalary();
	    sales.displayEmployeeDetails();
	}

}
