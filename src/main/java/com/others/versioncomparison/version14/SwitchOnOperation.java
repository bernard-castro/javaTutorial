package com.others.versioncomparison.version14;

public class SwitchOnOperation {

    static void main() {
        String day1 = "MONDAY";
        boolean isTodayHoliday1;
        switch (day1) {
            case "MONDAY":
            case "TUESDAY":
            case "WEDNESDAY":
            case "THURSDAY":
            case "FRIDAY":
                isTodayHoliday1 = false;
                break;
            case "SATURDAY":
            case "SUNDAY":
                isTodayHoliday1 = true;
                break;
            default:
                throw new IllegalArgumentException("What's a " + day1);
        }
        System.out.println(isTodayHoliday1);

        String day2 = "SATURDAY";
        boolean isTodayHoliday2 = switch (day2) {
            case "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY" -> false;
            case "SATURDAY", "SUNDAY" -> true;
            default -> throw new IllegalArgumentException("What's a " + day2);
        };
        System.out.println(isTodayHoliday2);
    }

}
