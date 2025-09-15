/**
 * 
 */
package basics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Author :Riddhi.Shukla
 *Date  :Aug 30, 2025
 * Time    :10:35:42 AM
 * project :CoreJava

 */

/**
 * 
 */
public class BufferReaderDemo {

	/**
	 * @param args
	 * @throws IOException 
	 * @throws NumberFormatException 
	 */
	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		InputStreamReader r = new InputStreamReader(System.in);

		BufferedReader br = new BufferedReader(r);
		System.out.println("enter your name");
		String name= br.readLine();
		System.out.println("enter your age");
		int age = Integer.parseInt(br.readLine());
		System.out.println("eneter your salary");
		float salary=Float.parseFloat(br.readLine());

		System.out.println("WELCOME" +name+"., your age is" +age+".,your salary is"+salary);
	}

}
