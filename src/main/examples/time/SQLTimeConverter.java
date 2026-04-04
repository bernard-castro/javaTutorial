package time;

import java.sql.Time;

public class SQLTimeConverter {
    public static void main(String[] args) {
        Time time = new Time(10275413598L);
        System.out.println("time: '" + time.toLocalTime() + "'");
    }
}
