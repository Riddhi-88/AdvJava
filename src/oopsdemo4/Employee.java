/**
 * 
 */
package oopsdemo4;

/**
* Author :Riddhi.Shukla
* Date  :Sep 5, 2025
* Time    :2:31:57 PM
* project :CoreJava
*/


public abstract class Employee {
	
	private String name;
	protected double basic;
	private String address;
  
  
  
  
  
  
  public Employee(String name, double basic, String address) {
		this.name = name;
		this.basic = basic;
		this.address = address;
	}

  void show() {
        System.out.println("Name: \t\t\t" + name);
        System.out.println("Address: \t\t" + address);
        System.out.println("Basic: \t\t\t" + basic);
    }
	
	double deduction(int leave) {
		double lessPay;

		if(leave==0)
		{
			lessPay=0;
		}
		else if (leave <= 5) {
			lessPay = (0.25 * basic);
		} 
		
		else {
			lessPay = (0.5 * basic);
		}
		return lessPay;
	}
	// abstract method. Totalpay is different for various employees
	abstract double totalPay();

}

class Manager extends Employee {
	private String department;

	public Manager(String name, double basic, String address, String department) {
		super(name, basic, address);
		this.department = department;
	}

	@Override
	double totalPay() {
		double totalAmount = 0;
        double houseRentAllowance = (basic * 0.08);
        double dearnessAllowance = (basic * 0.3);
        double medicalAllowance = 1500;
        totalAmount = basic + houseRentAllowance
        + dearnessAllowance + medicalAllowance;
        return totalAmount;
        
        
	}
  void show() {
        super.show();
        System.out.println("Department: \t\t" + department);
    
	}
	
}
 