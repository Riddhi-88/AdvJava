/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :4:21:53 PM
* project :CoreJava
*/

/**
 * 
 */
public class Devloper extends Employee{


	private  String skillset;
	private  String projectName;
	public Devloper(int empId, String name, String skillset, String projectName) {
	super(empId, name);
	this.skillset = skillset;
	this.projectName = projectName;
	
}


// method to display developer details
	public void displayDeveloperDetails() {
		// call parent class method
		
		System.out.println("Skill Set: " + skillset);
		System.out.println("Project Name: " + projectName);
	}





}
