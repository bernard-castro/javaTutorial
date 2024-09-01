package time;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateToMillis {

	public static void main(String[] args) {
		String myDate = "2019/09/13 10:58:38 -0700";
		//String myDate = "2019/02/21 13:27:58 -0800";
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss Z");
		Date date;
		try {
			date = sdf.parse(myDate);
			long millis = date.getTime();
			System.out.println("millis: " + millis);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
