/**
 * 
 */
package oopsdemo4;

/**
* Author :Riddhi.Shukla
* Date  :Sep 6, 2025
* Time    :9:50:46 AM
* project :CoreJava
*/

/**
 * 
 */
public interface Shape {


		 //implicitly public, static and final
	    public String LABEL="Shape";
	     
	    //interface methods are implicitly abstract and public
	    void draw();
	     
	   public abstract double getArea();
	}

