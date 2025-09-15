

package oopdemo2;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :10:09:18 AM
* project :CoreJava
* Program to Demonstrate MultiLevel Inheritance
*/


public class Staff {

private int staffId;
    private String name;
    protected float basic,hra;     //protected variables can be accessed in Child class
	public Staff(int staffId, String name, float salary) {
		this.staffId = staffId;
		this.name = name;
		this.basic = salary;
		
	}
    

    void getHRA() {
        hra=(basic*60)/100;
        System.out.println("HRA :"+hra);
    }
    void display() {
        System.out.println(staffId+" "+name+" "+basic);
    }
    void printSal() {
        System.out.println("Total Salary : "+(basic+hra));
    }

}
//Manger is staff
class Manager extends Staff {
	 protected float da;
	    private float gross;
		public Manager(int staffId, String name, float salary) {
			super(staffId, name, salary);
			
		}
	    
		 void getDA() {
		        da=(basic*60)/100;
		        System.out.println("Dearness Allowance : "+da);
		    }
		    void print() {
		        gross=basic+hra+da;
		        System.out.println("Total Salary of Manager : "+gross);
		    }
}

class Director extends Manager{
	private float ta,gross;

	public Director(int staffId, String name, float salary) {
		super(staffId, name, salary);
	}
	void getTA() {
        ta=(basic*30)/100;
        System.out.println("Travelling Allowance : "+ta);
    }
    void print() {
        gross=basic+hra+da+ta;
        System.out.println("Total Salary of Director : "+gross);
    }
}