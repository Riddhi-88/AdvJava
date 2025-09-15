package collectiondemo.listdemo;

import java.util.ArrayList;
import java.util.Collections;

/**
* Author :Riddhi.Shukla
* Date  :Sep 9, 2025
* Time    :10:20:56 AM
* project :CoreJava
*/

public class ArrayListDemo1 {

	public static void main(String[] args) {
		ArrayList<String> p1 = new ArrayList<String>();
		
		p1.add("java");
		p1.add("ruby");
		p1.add("c++");
		p1.add("java");
		p1.add("python");
		
		System.out.println("programming languages are: " +p1 );
		
		System.out.println("element at index 1 : " +p1.get(1));
		System.out.println("Does arraylist contains element java ? : " +p1.contains("java"));
		
		p1.add(2,"oracle");
		System.out.println("programming list " +p1);
		
		System.out.println("Is Array List empty? " +p1.isEmpty());
		System.out.println("the position of python "+p1.indexOf("Python"));
		System.out.println("size of array list is "+p1.size());
		
		
		ArrayList<Integer> marks= new ArrayList<Integer>();
		 marks.add(78);
		 marks.add(90);
		 marks.add(89);
		 marks.add(88);
		 marks.add(76);
		 
		// marks.add("Hello"); //Compiler Error - Type Safety

	        System.out.println("The Marks ArrayList is :"+marks);
	        System.out.println("The Size of Marks ArrayList is : "+marks.size());
	        System.out.println("The Marks at 3rd index is : "+marks.get(3)); // AutoUnboxing - Convert Object to primitive type

	        Collections.sort(marks);
	        System.out.println("Marks ArrayList after Sorting :"+marks);
	}

}
