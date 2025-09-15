
package oopsdemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :12:43:01 PM
* project :CoreJava
* 
* 
* Java program to perform addition of 2 Times
 * t1 --> 12 : 45 :55 
 * t2 --> 10 : 30 :30
 *        23    16 :25
 * 
 * t1 + t2
 *   if sec> 60 .. mins should be incremented & sec -60,,
 *   if min> 60  ... hrs should be incremented & min -60
*/


public class Time {
	private int hrs;
	private int min;
	private int sec;
	public Time(int hrs, int min, int sec) {
		this.hrs = hrs;
		this.min = min;
		this.sec = sec;
	}
	
	public void add(Time obj) {
		this.sec+=obj.sec;
		this.min+=obj.min;
		this.hrs+=obj.hrs;
		if(this.sec>60) {
			this.sec=this.sec-60;
			//this.sec=sec-60;
			this.min++;
		}
		if (this.min>60) {
			this.min=this.sec-60;
			this.hrs++;
			//min=min-60;
		}
	}
		
		 public void display()
			{
				System.out.println(+this.hrs+  ":"+this.min +":" +this.sec);
			}
			
		
	}
	

	
	


