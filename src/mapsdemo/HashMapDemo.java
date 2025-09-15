package mapsdemo;

import java.util.HashMap;
import java.util.Map.Entry;

/**
* Author :Riddhi.Shukla
* Date  :Sep 9, 2025
* Time    :2:45:53 PM
* project :CoreJava
*/

public class HashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		
		hm.put(111, "john");
		hm.put(222,"harry"); hm.put(444, "tom");
		hm.put(333, "mike"); hm.put(null,"dora");hm.put(null,"alice" );
		
		for (Entry<Integer, String> m : hm.entrySet()) {
			System.out.println(m.getKey()+" "+m.getValue());
		}
	}
}
