/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :4:20:33 PM
* project :CoreJava
*/


public class Employee {
	// parent class/base class/super class


	private int empId;
		private String name;
		public Employee(int empId, String name) {
			this.empId = empId;
			this.name = name;
		}
		  
		  void display()
			{
				System.out.println("********** Employee Details ***************");
				System.out.println("Employee Id :"+empId);
				System.out.println("Employee Name: "+name);
			}

}
