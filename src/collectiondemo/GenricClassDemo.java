package collectiondemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 8, 2025
* Time    :4:02:59 PM
* project :CoreJava
*/

public class GenricClassDemo {

	public static void main(String[] args) {
		Sample<String> s1= new Sample<String>("Java Genrics");
		System.out.println("Display from Genric class by passing string object" +s1.getData());
		
		Sample<Integer> s2 = new Sample<Integer>(200);
		System.out.println("Display from Genric class by passing Integer object" +s2.getData());
		
		Sample<Double> s3= new Sample<Double>(555.50);
		System.out.println("Display from Genric class by passing Double object"+s3.getData());
		

	}

}
