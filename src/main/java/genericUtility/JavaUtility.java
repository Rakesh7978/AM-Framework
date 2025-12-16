package genericUtility;

import java.util.Date;
import java.util.Random;

/**
 * This Class Consists of methods related to java
 * @author RK
 */

public class JavaUtility {
	
	/**
	 * This method is used to generate random integer number between the range
	 * 1-1000
	 * 
	 * @return
	 */
	
	public int toGeneraterandomNumber() {
		Random r = new Random();
		int randomNumber = r.nextInt(1000);
		return randomNumber;
				
	}
	
	public String toGetSystemDateAndTime() {
		Date d = new Date();
		String date[]  = d.toString().split(" ");
		
		String day = date[0];
		String month = date[1];
		String date1 = date[2];
		String time = date[3].replace(":", "-");
		String year = date[5];
		
		String finalDate = day+ " "+month+ " "+date1+" " +time +"  "  +year;
		return finalDate;
	
	}

}
