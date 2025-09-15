package collectiondemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 9, 2025
* Time    :4:13:20 PM
* project :CoreJava
*/
// java comparable interface is used to order the objects of user defined class.
// it provide single sorting sequnece only
public class Student  implements
Comparable<Student>{
	
	

	int rollno;
	String name;
	int age;
	Student(int rollno, String name, int age) {
		this.rollno = rollno;
		this.name = name;
		this.age = age;
	}

	

	@Override
	public int compareTo(Student st) {
		if(age==st.age)
			return 0;
		else if(age>st.age)
			return 1;
		else
			return -1;
	}
	
	

}
