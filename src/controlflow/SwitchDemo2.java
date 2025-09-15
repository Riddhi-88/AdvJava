/**
 * 
 */
package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :12:07:56 PM
* project :CoreJava

*/

/**
 * 
 */
public class SwitchDemo2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1,num2,result;
        String operator;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter 2 Numbers :");
        num1=scanner.nextInt();
        num2=scanner.nextInt();
        System.out.println("Enter Arithmetic Operator");
        operator=scanner.next();
        scanner.close();

        switch (operator){
            case "+":   result=num1+num2;
                        System.out.println("The Addition is : "+result);
                        break;
            case "-":   result=num1-num2;
                        System.out.println("The Subtraction is : "+result);
                        break;
            case "*":   result=num1*num2;
                        System.out.println("The Multiplication is : "+result);
                        break;
            case "/":   result=num1/num2;
                        System.out.println("The Division is : "+result);
                        break;
            default:
                        System.out.println("Invalid Operator");
                        break;
	}
        scanner.close();
	}

}
