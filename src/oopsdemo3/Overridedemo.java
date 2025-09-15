/**
 * 
 */
package oopsdemo3;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :3:16:36 PM
* project :CoreJava
*/
class Bank
{

	private String name;

	public Bank(String name) {
	this.name = name;
}

	 
	  int getRateOfInterest(){
	        return 0;
	    }
	    void display(){
	        System.out.println("Welcome to "+name+" Bank");
	    }

class SBI extends Bank{

	public SBI(String name) {
		super(name);
	}

	@Override
	int getRateOfInterest() {
		// TODO Auto-generated method stub
		return 5;
	}
	  
}

class ICICI extends Bank {
	public ICICI (String name) {
		super (name);
	}

	@Override
	int getRateOfInterest() {
		// TODO Auto-generated method stub
		return super.getRateOfInterest();
	}
		
}
class Axis extends Bank {

	public Axis(String name) {
		super(name);
	}

	@Override
	int getRateOfInterest() {
		// TODO Auto-generated method stub
		return super.getRateOfInterest();
	}
		
	}

	

	
	

		
}
		public class Overridedemo {
		
			public static void main(String[] args) {
				// TODO Auto-generated method stub

	}

}
