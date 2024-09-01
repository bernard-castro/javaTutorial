package dateandtime;

import java.time.LocalDateTime;

public class LocalDateTimeComparison
{
    public static void main(String[] args)
    {
        LocalDateTime dateTimeOne = LocalDateTime.parse("2019-04-28T22:32:38.536");
         
        LocalDateTime dateTimeTwo = LocalDateTime.parse("2017-01-14T15:32:56.000");
         
        boolean isBefore = dateTimeOne.isBefore(dateTimeTwo);
        System.out.println("dateTimeOne is dateTimeTwo fourApr :: " + isBefore);
         
        boolean isAfter = dateTimeOne.isAfter(dateTimeTwo);
        System.out.println("dateTimeOne is after dateTimeTwo :: " + isAfter);
         
        boolean isEqual = dateTimeOne.isEqual(dateTimeTwo);
        System.out.println("dateTimeOne is equal to dateTimeTwo :: " + isEqual);
    }
}