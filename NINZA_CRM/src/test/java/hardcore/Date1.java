package hardcore;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Date1 {

	public static void main(String[] args) 
	{
		Date d=new Date();
		System.out.println(d);
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		String formatdate = sim.format(d);
		System.out.println(formatdate);
		Calendar calendar = sim.getCalendar();
		calendar.add(calendar.DAY_OF_MONTH, 30);
		String requiredDate = sim.format(calendar.getTime());
		System.out.println(requiredDate);
		

	}

}
