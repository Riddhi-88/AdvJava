package collectiondemo;
import java.util.*;

/**
* Author :Riddhi.Shukla
* Date  :Sep 9, 2025
* Time    :4:45:44 PM
* project :CoreJava
*/

public class ComparatorDemo {

	public static void main(String[] args) {

		 
		 ArrayList<Devloper>  a1= new ArrayList<Devloper>();
				
				Devloper d1=new Devloper(103,"Mike","Java");
				Devloper d2=new Devloper(105,"Mary","Dot Net");
				Devloper d3=new Devloper(101,"Ravi","Angular");
				Devloper d4=new Devloper(102,"Hary","Php");
				Devloper d5=new Devloper(104,"Navin","Oracle");
				Devloper d6=new Devloper(109,"ann","c++");
				//adding developers to ArrayList
				a1.add(d1);a1.add(d2);a1.add(d3);a1.add(d4);a1.add(d5);
				
				System.out.println("-------- UnSorted-----------");
				for(Devloper i:a1)
				{
					System.out.println(i.getId()+" "+i.getName()+" "+i.getDomain());
				}
				
				// sort by Id
				Collections.sort(a1, new IdComparator()); // invoke compare method of IdComparator
				
				System.out.println("-------- Sort By Id-----------");
				for(Devloper i:a1)
				{
					System.out.println(i.getId()+" "+i.getName()+" "+i.getDomain());
				}
				
				//sort by Domain of developer
				Collections.sort(a1,new DomainComparator());
				
				System.out.println("-------- Sort By Domain-----------");
				for(Devloper i:a1)
				{
					System.out.println(i.getId()+" "+i.getName()+" "+i.getDomain());
				}

	}

}
