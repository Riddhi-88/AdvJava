package exceptiondemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :2:36:39 PM
* project :CoreJava
*/

public class ArraysTest {

	public static void main(String[] args) {
		/* Java program for General Exception Handling */


		String[] languages = {"C","C++","Java","Perl","Python"};

		        try {
		            for (int i = 0; i <=languages.length; i++) {
		            System.out.println(languages[i]);
		                }
		            }
		        catch (Exception e){
		            e.printStackTrace();
		        }
		        finally {
		            System.out.println("In Finally Block");
		        }
	}

}
