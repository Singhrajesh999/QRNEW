package utils;

import java.security.SecureRandom;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import org.openqa.selenium.remote.RemoteWebDriver;

public class GenericMethods {
	
	
	public String getCurrentDate(RemoteWebDriver driver) {
		DateFormat dateformat=new SimpleDateFormat("yyyy-MMM-d");
		Date date=new Date();
		return dateformat.format(date).toUpperCase();
	}
	

	public String getDateAndTime(String timeFormat){
		DateFormat dateFormat = new SimpleDateFormat(timeFormat);
		Calendar cal = Calendar.getInstance();
		return dateFormat.format(cal.getTime());
	}
	
	public String getCurrentDateAndTime(RemoteWebDriver driver) {
		DateFormat dateformat = new SimpleDateFormat("dd MMM yyyy HH:mm");  
	    Date date = new Date();  
	    return dateformat.format(date);
	}

	/**it will return Date as 11 jun 2020
	 * @param driver
	 * @return
	 */
	public String getCurrentDateWithDiffFormat(RemoteWebDriver driver) {
		DateFormat dateformat=new SimpleDateFormat("dd MMM yyyy");
		Date date=new Date();
		return dateformat.format(date);
	}

	public String getCurrentDateWithFormat(RemoteWebDriver driver) {
		DateFormat dateformat=new SimpleDateFormat("dd/MM/yyyy");
		Date date=new Date();
		return dateformat.format(date);
	}

	public String getEndDate(RemoteWebDriver driver, int difference) {

		SimpleDateFormat sdf = new SimpleDateFormat("M/d/yyyy");
		Calendar c = Calendar.getInstance();
		c.setTime(new Date()); // Now use today date.
		c.add(Calendar.DATE, difference); // Adding 3 days
		String output = sdf.format(c.getTime());
		return output;
	}

	public String getEndDateWithFormat(RemoteWebDriver driver) {
		DateFormat dateformat=new SimpleDateFormat("dd/MM/yyyy");
		Calendar c = Calendar.getInstance();
		c.setTime(new Date()); // Now use today date.
		c.add(Calendar.DATE, 3); // Adding 3 days
		String output = dateformat.format(c.getTime());
		return output.toUpperCase();
	}

	public String getCurrentTime(RemoteWebDriver driver) {
		DateFormat timeFormat=new SimpleDateFormat("HH:mm");
		Date date=new Date();
		return timeFormat.format(date);
	}
	
	
	/**
	 * this method use to get random alphabetics string of given length
	 * @param length in int
	 * @return string
	 */
	public String getStringOnly(int len){
		final String AB = "abcdefghijklmnopqrstuvwxyz";
		SecureRandom rnd = new SecureRandom();
		StringBuilder sb = new StringBuilder( len );
		for( int i = 0; i < len; i++ ) 
			sb.append( AB.charAt( rnd.nextInt(AB.length()) ) );
		return sb.toString();
	}

	/**
	 * this method use to get random numeric string of given length
	 * @param string
	 * @return int
	 */
	public int getOnlyNumber(String str) {
		int numberOnly=0;
		try {
			numberOnly= Integer.parseInt(str.replaceAll("[^0-9]", ""));
			return numberOnly;
		} catch (NumberFormatException e) {
			return numberOnly;
		}

	}
	
	public int getIntegerOnly() {
		Random rand = new Random();
		int rand_int = rand.nextInt(1000000000);
		return rand_int;
		}

	public  int generateRandomNumber(int digits) {
	    int minimum = (int) Math.pow(10, digits - 1); // minimum value with 2 digits is 10 (10^1)
	    int maximum = (int) Math.pow(10, digits) - 1; // maximum value with 2 digits is 99 (10^2 - 1)
	    Random random = new Random();
	    return minimum + random.nextInt((maximum - minimum) + 1);
	}
	
public boolean getDateMatcher(String expectedDate) throws ParseException {
		
	    SimpleDateFormat sdfrmt = new SimpleDateFormat("dd MMM yyyy");
	    sdfrmt.setLenient(false);
	    try
	    {
	        Date javaDate = sdfrmt.parse(expectedDate); 
	    }
	    catch (ParseException e)
	    {
	        return false;
	    }
	    return true;
	}
	
	
}