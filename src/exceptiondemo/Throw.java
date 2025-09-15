package exceptiondemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :3:29:43 PM
* project :CoreJava
*/

public class Throw {
	
	public static void hello(int a) {
		if(a==0)
			throw new ArithmeticException("pass Non Zero values");
		else 
			System.out.println(a);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		hello(100);
		hello(0);
		
		

	}

}
