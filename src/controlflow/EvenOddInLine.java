/**
 * 
 */
package controlflow;

/**
* Author :Riddhi.Shukla
   *Date  :Sep 1, 2025
* Time    :12:52:35 PM
* project :CoreJava

*/

/**
 * 
 */
public class EvenOddInLine {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i =1;
		System.out.println("ODD"+"\t"+"  EVEN");
		while(i<=10) {
			
			if(i%2 !=0) {
				
				System.out.print(i +"\t" );
			}
			else {
				
				System.out.println("\t"+i);
			}
			i++;
		}
		

	}

}
