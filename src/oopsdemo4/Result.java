package oopsdemo4;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :11:47:38 AM
* project :CoreJava
*/

public class Result extends Candidate implements Exam{
	
	public Result (String name,int roll_no, int mark1, int mark2) {
		
		super (name , roll_no, mark1,mark2);
		System.out.println("******************result***********");
	}
  
  

	

	@Override
	public void percent_cal() {
		// TODO Auto-generated method stub

int total=(mark1+mark2);
		float percent=total*100/200;
		System.out.println ("Percentage: "+percent+"%");


	}
	

}
