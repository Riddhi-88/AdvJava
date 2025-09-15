package collectiondemo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/**
* Author :Riddhi.Shukla
* Date  :Sep 9, 2025
* Time    :4:19:38 PM
* project :CoreJava
*/

public class ComparableDemo {

	public static void main(String[] args) {
		
		ArrayList<Student> al= new ArrayList<Student>();
        al.add(new Student (111 ,"john",78));
        al.add(new Student (222 ,"anny",67));

        al.add(new Student (333,"charlie",56));
        al.add(new Student (444 ,"nike",31));
        al.add(new Student (555 ,"jack",34));

        
        Collections.sort(al);
        for (Student s: al) {
        	System.out.println(s.rollno+" " +s.name+" "+s.age);
        }
        Collections.sort(al);
        
        System.out.println("************Student sorted list*********");
        for (Student s: al) {
        	System.out.println(s.rollno+" " +s.name+" "+s.age);

	}

}
}
