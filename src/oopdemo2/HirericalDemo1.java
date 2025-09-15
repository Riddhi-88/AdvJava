/**
 * 
 */
package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :10:41:42 AM
* project :CoreJava
* Java program to implement Hierarchical Inheritance
 * 
 * 				Doctor
 *     Specialist	 NonSpecialist
 
 
 
*/

/**
 * 
 */
public class HirericalDemo1 {


	public static void main(String[] args) {

		 
		 
		 //invoke child class Specialist constructor
				Specialist spObj=new Specialist(1001,"Mary","New York","Cardiologist");
				Specialist spObj2=new Specialist(1009,"hary","New York","ENT");
				Specialist spObj3=new Specialist(1007,"cary","New York","Cardiologist");
				
				spObj.display(); // invoke child class Specialist display() method
				
				//invoke child class NonSpecialist constructor
				NonSpecialist nspObj=new NonSpecialist(1005,"John","Sydney");
				
				nspObj.display();// invoke base class Doctor display() method
				
		
		

	}

}
