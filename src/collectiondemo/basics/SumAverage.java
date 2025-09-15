/**
 * 
 */ 
package basics;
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
sc.nextLine();
System.out.println("enter your name");
String name =sc.nextLine();
sum=a+b+c;
avg=sum/3;
System.out.println("sum of three no is"+sum);
System.out.println("average is" +avg);
	}

}
