/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :10:37:44 AM
* project :CoreJava

*/

/**
 * 
 */
public class StudentResult {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scanner=new Scanner(System.in);
	        int rollNumber;
	        String name;
	        float marks1,marks2,marks3,marks4,marks5,total,agg;

	        System.out.println("********** Enter Student Details ***************");
	        System.out.println("Enter Student Roll Number   : ");
	        rollNumber=scanner.nextInt();
	        System.out.println("Enter Student Name          :");
	        name=scanner.next();
	        System.out.println("Enter Marks of 5 Subjects   :");
	        marks1=scanner.nextInt();
	        marks2=scanner.nextInt();
	        marks3=scanner.nextInt();
	        marks4=scanner.nextInt();
	        marks5=scanner.nextInt();
	        scanner.close();

	        total=marks1+marks2+marks3+marks4+marks5;
	        agg=(100*total)/500;

	        System.out.println("************* Student Result *******************");
	        System.out.println("Roll Number                 :"+rollNumber);
	        System.out.println("Student Name                :"+name);
	        System.out.println("Total Marks                 :"+total);
	        System.out.println("Aggregate                   :"+agg);
	        
	        if(agg >= 85) {
	        	System.out.println("Result                  : Distinction");
	        }
	        else if(agg >= 60) {
	        	System.out.println("Resukt is                : first class");
	        }
	        else if(agg > 50) {
	        	System.out.println("Result is                  : Second class");
	        }
	        else if(agg >=30) {
	        	System.out.println(" Result is                  : pass class");
	        }
	        else {
	        	System.out.println("result is                    :Fail");
	 
	        }
	        System.out.println("***************************************");
	        scanner.close();
	}

}
