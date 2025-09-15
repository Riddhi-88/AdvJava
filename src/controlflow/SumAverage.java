/**
 * 
 */ 
package controlflow;
import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Aug 30, 2025
* Time    :9:39:14 AM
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
int a,b,c,sum;
float avg;
Scanner sc= new Scanner(System.in);
System.out.println("enter 3 no");
a=sc.nextInt();
b=sc.nextInt();
c=sc.nextInt();

if((a>100)&&(b>100)&&(c>100)){

sum=a+b+c;
avg=sum/3;
System.out.println("sum of three no is"+sum);
System.out.println("average is" +avg);
System.out.println("The avaerage of 3 number is" +String.format("%.2f",avg));
	}
else {
	System.out.println("eneter number greater than 100");
}
sc.close();
}
}
