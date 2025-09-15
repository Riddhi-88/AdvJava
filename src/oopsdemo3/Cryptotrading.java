/**
 * 
 */
package oopsdemo3;

/**
* Author :Riddhi.Shukla
* Date  :Sep 4, 2025
* Time    :4:42:12 PM
* project :CoreJava
*/

public class Cryptotrading extends Trading {

	public Cryptotrading(double tradeAmount) {
		super(tradeAmount);
	}

	@Override
	public void tradeDetails() {
		// TODO Auto-generated method stub


		 System.out.println("Crypto Trading: Trading digital currencies like Bitcoin, Ethereum.");
		        System.out.println("Amount invested = " + tradeAmount);
		        
		        
		
	}

	@Override
	public double calculateProfitLoss() {
		// TODO Auto-generated method stub
		System.out.println("Amount Invested=" + tradeAmount);
		return tradeAmount * 0.20;
	}
	
}
