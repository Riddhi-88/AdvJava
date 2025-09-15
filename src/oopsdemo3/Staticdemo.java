/**
 * 
 */
package oopsdemo3;

/**
* Author :Riddhi.Shukla
* Date  :Sep 5, 2025
* Time    :11:31:48 AM
* project :CoreJava
*/

class Count{
	private static int cnt;
	private int a;
	Count(){
		cnt++;
		a=100;
	}


public static void display() {
	System.out.println("The number of objects : "+cnt);
}


public void print(){
    System.out.println("Instance Method Variable : "+a);
}
}
public class Staticdemo {

	public static void main(String[] args) {
		
		Count c1=new Count();
		Count c2=new Count();
		Count c3=new Count();
		Count c4=new Count();

		
		c1.print();
		Count.display();
		
		


	}

}



