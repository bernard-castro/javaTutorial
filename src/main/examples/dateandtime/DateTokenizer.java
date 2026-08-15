package dateandtime;

import java.util.Date;
import java.util.Locale;
import java.util.StringTokenizer;


public class DateTokenizer {

    public static final String dateSeparatorChars = "/-., ";

    /**
     * @param args
     */
    static void main(String[] args) {
        boolean showDate = true;
        boolean showTime = false;
        Date defaultDate = new Date();
        String dateString = "3 July 2008 r.";
        String timeString = "";
        String datePattern = "dd MM yyyy";
        String timePattern = "";

        Locale installationLocale = new Locale("ru", "RU");

        String dateSepChars = dateSeparatorChars;
        dateSepChars = "/-, ";

        StringTokenizer patternTokenizer = new StringTokenizer(datePattern, dateSepChars);
        StringTokenizer inputTokenizer = new StringTokenizer(dateString, dateSepChars);

        String patternToken = null;
        String inputToken = null;
        boolean yearNeedsToBeAdjusted = false;

        while (showDate && patternTokenizer.hasMoreTokens()) {
            try {
                patternToken = patternTokenizer.nextToken();
                inputToken = inputTokenizer.nextToken();
                if ((patternToken != null) && (inputToken != null)) {
                    if (patternToken.equals("yyyy")) {
                        if (inputToken.length() <= 2) {
                            patternToken = "yy";
                            yearNeedsToBeAdjusted = true;
                        }
                    } else if (patternToken.equals("yy")) {
                        if (inputToken.length() > 2) {
                            patternToken = "yyyy";
                        } else {
                            yearNeedsToBeAdjusted = true;
                        }
                    }

                    // For both Java 1 and 2, year is stored relative to 1900.
                    // So 2001 is stored as 101, 1999 is stored as 99.
                    // For Java 1, 1 is interpreted as 2001 and stored as 101.
                    // For Java 2, 1 is interpreted as AD 1 and stored as -1899.
                    // For Java 1 and 2, 01 is interpreted as 2001 and stored as 101.
                    // Since we presumed that most people are not interested in
                    // ancient hisotry, we will force treat 1 as 2001 (or whatever
                    // year make sense business-wise).
                    //
                    // In here we will trap one-digit year and prepend 0 to the string.
                    // For example, 3 will be converted to 03.
                    //
                    // (Those interested in ancient history can input dates as 001,
                    // which will be treated as AD 1.)
                    // dre - #96952 4/3/2002
                    if (patternToken.equals("yyyy") || patternToken.equals("yy")) {
                        if (inputToken.length() == 1) {
                            inputToken = "0" + inputToken;
                        }
                    }

                    datePattern = datePattern + " " + patternToken;
                    dateString = dateString + " " + inputToken;
                }
            } catch (Exception e) {
                System.out.println("1: Exception: " + e.getMessage());
            }
        }

        String pattern = (datePattern + " " + timePattern).trim();
        String dateTime = (dateString + " " + timeString).trim();

        SDFHandle sdf = null;

//        try {
//            if (showTime && !showDate) {
//                if (defaultDate == null) {
//                    // default it to current date if null
//                    defaultDate = new Date();
//                }
//                pattern = "dd-MM-yyyy" + " " + pattern;
//                int day   = defaultDate.getDate();
//                int month = 1 + defaultDate.getMonth();
//                int year  = 1900 + defaultDate.getYear();
//                util = day + "-" + month + "-" + year + " " + util;
//            }
//
//			// by the time we reached this point, we are sure that
//			// the util format enterred by the user was valid
//			// and can be converted to a Date object.
//			// However, we also need to check if the date value
//			// entered is valid (for example, 1/32/2002 is not a
//			// valid date value).
//			// We set SimpleDateFormat lenient value to false,
//			// so the parser will catch such error and throw
//			// a ParseException (which will then be converted
//			// to InvalidDateException - see catch clause).
////            sdf = getDateFormat(pattern, installationLocale);
//			sdf.sdf.setLenient(false);
////            sdf.sdf.setTimeZone(serverTZ);
////            date = sdf.sdf.parse(util);
//
////            if (yearNeedsToBeAdjusted) {
////                int year = date.getYear();
////                // making sure that the year part is Y2K compliant.
////                // e.g. 12/14/01   --> December 14, 2001
////                // e.g. 12/14/51   --> December 14, 1951
////                // e.g. 12/14/50   --> December 14, 2050
////                // e.g. 12/14/100  --> December 14, 0100
////                // e.g. 12/14/001  --> December 14, 0001
////                // e.g. 12/14/2001 --> December 14, 2001
////                if ((year < 100) && (year >= 0)) {
////                    if (year <= 50) {
////                        // set date as 20xx
////                        date.setYear(year + 100);
////                    } else {
////                        // set date as 19xx
////                        date.setYear(year);
////                    }
////                }
////            }
//        } catch (ParseException e) {
//        	e.printStackTrace();
//        } finally {
//        }

//		return date;

    }

}
