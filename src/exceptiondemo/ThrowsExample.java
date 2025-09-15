package exceptiondemo;

import java.io.IOException;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :3:50:19 PM
* project :CoreJava
*/

public class ThrowsExample {

	
	void myMethod(int a) throws IOException,ArithmeticException
	{
		if(a==1)
			throw new IOException("IO Exception Occurred");
		else 
			throw new ArithmeticException("ArithmeticException");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThrowsExample t = new ThrowsExample();
		try {
			t.myMethod(1);
		}
		catch(Exception ex)
		{
			System.err.println(ex);
		}

	}

}
