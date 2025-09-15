/**
 * 
 */
package oopsdemo;

/**
* Author :Riddhi.Shukla
* Date  :Sep 3, 2025
* Time    :10:34:27 AM
* project :CoreJava
*/

//Java Program to implement instance class & main class in a Single file


class Lamp 
{
	// stores the value for light
		  // true if light is on
		  // false if light is off
	    
	    boolean isOn;
	    //method to turn On the light
	     
	     void turnOn() {
	    	 isOn=true;
	    	 System.out.println("Light on? " +isOn);
	     }
	     
	     
	     void turnOff() {
	    	 isOn=false;
	    	 System.out.println("Light on? " +isOn);
	     }
	    
}
public class LampTest {

	
	public static void main(String[] args) {
		  
	     // create Lamp objects led & halogen
	     
		Lamp led=new Lamp();
		Lamp halogen =new Lamp();
		
	     //switch on led & halogen
		led.turnOn();
		halogen.turnOn();
		
		//switch off led & halogen
		led.turnOff();
		halogen.turnOff();
		
		

	}

}
