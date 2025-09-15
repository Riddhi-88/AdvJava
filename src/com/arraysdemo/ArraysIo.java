/**
 * 
 */
package arraysdemo;

import java.util.Arrays;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
* Date  :Sep 2, 2025
* Time    :10:02:58 AM
* project :CoreJava
*/

/**
 * 
 */
public class ArraysIo {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] marks= {78,56,89,90,58,70,66,76,44,60};
		System.out.println("***********Arrays of marks**********");
		for (int i = 0; i < marks.length; i++) {
			System.out.println(marks[i]+"\t");
		}
		System.out.println();
		System.out.println("The size of array is: "+marks.length);
		System.out.println("first element of array is " +marks[0]);
		System.out.println("last elemetnt is " +marks[marks.length-1]);
		
	//Enter value to array at run time
	System.out.println("********************");
	Scanner scanner = new Scanner(System.in);
	System.out.println("eneter total no of students :");
	int n=scanner.nextInt();
    int marks2[]= new int[n];
    
    System.out.println("Enter marks2 array element");
    for (int i = 0; i <n; i++) {
    	marks2[i]=scanner.nextInt();
		
	}
	
 for (int i = 0; i < marks2.length; i++) {
	 System.out.println(marks2[i]+" ");
	
}
 System.out.println();
 System.out.println("Display marks array without loop");
 System.out.println(Arrays.toString(marks));
 scanner.close();
	}

}
