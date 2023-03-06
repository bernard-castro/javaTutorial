package dateandtime;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;


public class DateFormatSymbolsEx {

	public static void main(String[] args) {
		String pattern1 = "yyyy.MM.dd G 'at' HH:mm:ss a z w %";
		//Locale aLocale = new Locale("ru", "RU");
		Locale aLocale = Locale.ENGLISH;
		//SimpleDateFormat sdf = new SimpleDateFormat(pattern1, new DateFormatSymbols(aLocale));
		DateFormatSymbols dfs = new DateFormatSymbols(aLocale);
		String[] newEras = new String[]{"bdRU", "adRU"};
		dfs.setEras(newEras);
		String[] newAmpms = new String[]{"amRU", "pmRU"};
		dfs.setAmPmStrings(newAmpms);
		/*
		 * String[][] 	zoneStrings    	Localized names of time zones in this locale. This is a two-dimensional array of strings of size n by m, where m is at least 5. Each of the n rows is an entry containing the localized names for a single TimeZone. Each such row contains (with i ranging from 0..n-1):
		 * zoneStrings[i][0] - time zone ID
		 * zoneStrings[i][1] - long name of zone in standard time
		 * zoneStrings[i][2] - short name of zone in standard time
		 * zoneStrings[i][3] - long name of zone in daylight saving time
		 * zoneStrings[i][4] - short name of zone in daylight saving time
		 * 
		 * Id, Short Name, Long Name, Hour:Time from GMT
		 * ACT, CST, Central Standard Time (Northern Territory) 9:30
		 * AET, EST, Eastern Summer Time (New South Wales) 10:0
		 * AGT, ART, Argentine Time -3:0
		 * ART, EET, Eastern European Time 2:0
		 * AST, AKST, Alaska Standard Time -9:0
		 * Africa/Abidjan, GMT, Greenwich Mean Time 0:0
		 * Africa/Accra, GMT, Greenwich Mean Time 0:0
		 * Africa/Addis_Ababa, EAT, Eastern African Time 3:0
		 * Africa/Algiers, CET, Central European Time 1:0
		 * Africa/Asmera, EAT, Eastern African Time 3:0
		 * Africa/Bamako, GMT, Greenwich Mean Time 0:0
    	 * Africa/Bangui, WAT, Western African Time 1:0
		 */
		String[][] newZoneStrings = new String[][]{{"America/Los_Angeles", "longPst", "shortPst", "longPst", "shortPst"}};
		dfs.setZoneStrings(newZoneStrings);
		SimpleDateFormat sdf = new SimpleDateFormat(pattern1);
		//dfs.setLocalPatternChars("w");
		sdf.setDateFormatSymbols(dfs);
		System.out.println(sdf.format(new Date()));
		//getAvailableTimeZones();
	}

	  public static void getAvailableTimeZones() {
		    String[] ids = TimeZone.getAvailableIDs();
		    for (String id : ids) {
		      System.out.println(id);
		    }
	  }
}
