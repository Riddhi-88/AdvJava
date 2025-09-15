package oopsdemo4;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :11:33:50 AM
* project :CoreJava
*/

public class College {
	String name;
	int id;
	String universty;
	String course;
	public College(String name, int id, String universty, String course) {
		this.name = name;
		this.id = id;
		this.universty = universty;
		this.course = course;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getName() {
		return name;
	}
	public int getId() {
		return id;
	}
	public String getUniversty() {
		return universty;
	}
	
	

}
