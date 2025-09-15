/**
 * 
 */
package arraysdemo;

import java.util.Arrays;

/**
* Author :Riddhi.Shukla
* Date  :Sep 2, 2025
* Time    :10:29:40 AM
* project :CoreJava
*/

/**
 * 
 */
public class SumAverage {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Compute Sum and Average of Array Elements
		 
		 
		   int[] numbers={2,-9,0,5,12,-25,22,9,8,12};
		        int sum=0;
		        float avg=0.00f;

		        //Access Array elements using For each loop
		        for(int i:numbers){
		            sum+=i; //sum array elements
		        }

		        avg=(float)sum/numbers.length;

		        System.out.println("The Array Contents : "+ Arrays.toString(numbers));
		        System.out.println("The Sum of Array Elements : "+sum);
		        System.out.println("The Average of Array Elements : "+avg);

	}

}
