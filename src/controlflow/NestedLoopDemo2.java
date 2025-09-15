/**
 * 
 */
package controlflow;

/**
* Author :Riddhi.Shukla
* Date  :Sep 1, 2025
* Time    :4:16:36 PM
* project :CoreJava
*/

/**
 * 
 */
public class NestedLoopDemo2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int weeks=3,days=7,i=1;
		while(i<=weeks) {
			System.out.println("week :" +1);
			for(int j=1;j<=days ;j++) {
				System.out.println("\t"+"Day :" +j);
			}
			i=i+1;
		}

	}

}
