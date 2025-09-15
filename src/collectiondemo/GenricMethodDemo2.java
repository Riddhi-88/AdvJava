package collectiondemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 8, 2025
* Time    :4:18:32 PM
* project :CoreJava
*/

public class GenricMethodDemo2 {
		<T> void show(T  a) {
			System.out.println("the genric values is: "+a);
			
		}
		<V,T> void hello(V a, T b)
		{
			System.out.println(a.getClass().getName() +" = "+a+" ");
			System.out.println(b.getClass().getName()+" = "+b);	
			
				
		}

	
	public static void main(String[] args) {


GenricMethodDemo2 gd=new GenricMethodDemo2();
		
		gd.show(100);
		gd.show(1000.50);
		gd.show("Generics in Java");
		gd.show('A');
		gd.show(true);
		gd.show(10.0f);
		gd.show(10L);
		
		System.out.println();
		
		gd.hello(101, "James Gosling");
		gd.hello("Rod Jhonson","Spring");
		gd.hello("Java", 8);
		gd.hello(120, 200.50);
	}

}
