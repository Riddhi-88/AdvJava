package oopsdemo4;

/**
* Author :Riddhi.Shukla
* Date  :Sep 5, 2025
* Time    :4:27:55 PM
* project :CoreJava
*/

public class AdminStaff extends HospitalStaff {
	
	private String role;
	
    
public void processPaperwork() {
System.out.println(getName() + " is processing hospital paperwork.");
}

	public AdminStaff(String name, String id, String department, String role) {
		super(name, id, department);
		this.role = role;
	}

	@Override
	public void performDuties() {
		// TODO Auto-generated method stub
		 System.out.println(getName() + " is performing " + role+"task in the"
	             +getDepartment() + " department ");
	             	
	}
	 

       
             
}

        



