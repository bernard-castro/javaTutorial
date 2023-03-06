package dateandtime;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

public class GregorianCalendarTest {

    /**
     * @param args
     */
    public static void main(String[] args) throws ParseException, DatatypeConfigurationException {
        GregorianCalendar gc = new GregorianCalendar();
        System.out.println("gc.toString(): " + gc.toString());
        Calendar c = Calendar.getInstance();
        System.out.println("c.toString(): " + c.toString());

//        DateFormat format = new SimpleDateFormat("E. M/d");
//        String dateStr = "Thu. 03/01";
//        Date date = format.parse(dateStr);

        Date date = new Date();
        System.out.println("date: " + date);

        GregorianCalendar gregory = new GregorianCalendar();
        gregory.setTime(date);
        System.out.println("gregory.toString(): " + gregory.toString());

        XMLGregorianCalendar calendar = DatatypeFactory.newInstance().newXMLGregorianCalendar(
                gregory);
        System.out.println("calendar.toString(): " + calendar.toString());
        System.out.println("calendar.toXMLFormat(): " + calendar.toXMLFormat());
    }

}
