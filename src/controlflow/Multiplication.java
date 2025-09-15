package controlflow;

import java.util.Scanner;

/**
* Author :Riddhi.Shukla
* Date  :Sep 1, 2025
* Time    :3:14:53 PM
* project :CoreJava
*/

public class Multiplication {

	public static void main(String[] args) {
		// Program to display Multiplication Table of a number
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter the number");
    int a= sc.nextInt();
    System.out.println("Multiplication of "+a +"is :");
    for(int i=1;i<=10;i++) {
    	System.out.println(a +" * "  +i +" = " +a*i);
    }
	}

}
