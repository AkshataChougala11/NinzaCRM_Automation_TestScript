package genericUtilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

public class JavaUtility {
	
	public int getRandomCount() {
		Random random=new Random();
		int RandomCount = random.nextInt();
		
		return RandomCount;
	}
	
	public String getRandomString() {
		
		String RandomID = UUID.randomUUID().toString().replace("-", "").replaceAll("[0-9]", "").substring(0,5);
		
		return RandomID;
	}
	
	public String getExpectedDate(int num) {
		
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,num);
		String reqDate = sim.format(cal.getTime());
		
		return reqDate;
		
	}
	
	public String getSystemDate() {
		
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		String currentDate = sim.format(date);
		
		return currentDate;
	}

}
