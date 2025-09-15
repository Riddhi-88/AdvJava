/**
 * 
 */
package oopsdemo3;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :4:34:01 PM
* project :CoreJava
*/

/**
 * 
 */
public class Trading {
	protected void name() {
		
	} double tradeAmount;

	public Trading(double tradeAmount) {
		this.tradeAmount = tradeAmount;
	}
	  public void tradeDetails() {
	        System.out.println("General Trading: Amount invested = " + tradeAmount);
	    }

	    // Profit/Loss calculation (default)
	    public double calculateProfitLoss() {
	        return 0; // No calculation for general trading
	    }

}
