package packagedemo;

import com.coforge.training.microsoftproj.OperatingSystem;
import com.coforge.training.oracleproj.Database;

/**
* Author :Riddhi.Shukla
* Date  :Sep 8, 2025
* Time    :10:38:16 AM
* project :CoreJava
*/

public class SoftwareList {

	public static void main(String[] args) {
		OperatingSystem op1= new OperatingSystem();
		Database db1= new Database();
		
		System.out.println("************ list of operating system from microsoft************");
		op1.listSoftware();
		
		System.out.println("***********");
		 
		System.out.println("******** list of databse from oracle***********");
		db1.printSoftware();
		

	}

}
