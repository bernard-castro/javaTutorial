package com.company.codility;

import java.util.Set;
import java.util.TreeSet;

class LongestSleepingTime2 {

    Meeting mon;
    Meeting tue;
    Meeting wed;
    Meeting thu;
    Meeting fri;
    Meeting sat;
    Meeting sun;

    public LongestSleepingTime2() {
        mon = new Meeting("Mon");
        tue = new Meeting("Tue");
        wed = new Meeting("Wed");
        thu = new Meeting("Thu");
        fri = new Meeting("Fri");
        sat = new Meeting("Sat");
        sun = new Meeting("Sun");

        mon.next = tue;
        tue.next = wed;
        wed.next = thu;
        thu.next = fri;
        fri.next = sat;
        sat.next = sun;
    }

    public int solution(String S) {
        // write your code in Java SE 8
        // LocalTime tMon = LocalTime.of(hour, minute);

        String[] sArr = S.split("\n");

        for (String s : sArr) {
            //System.out.println(String.format("\"%s\"", s));
            processTimeOfDay(s);
        }

//		System.out.println(String.format("Mon:\n%s", mon.toString()));
//		System.out.println(String.format("Tue:\n%s", tue.toString()));
//		System.out.println(String.format("Wed:\n%s", wed.toString()));
//		System.out.println(String.format("Thu:\n%s", thu.toString()));
//		System.out.println(String.format("Fri:\n%s", fri.toString()));
//		System.out.println(String.format("Sat:\n%s", sat.toString()));
//		System.out.println(String.format("Sun:\n%s", sun.toString()));

//		Mon 05:00-13:00
//		Mon 15:00-21:00
//		Tue 03:30-18:15
//		Tue 19:00-20:00
//		Wed 04:25-15:14
//		Wed 15:14-22:40
//		Thu 00:00-23:59
//		Fri 05:00-10:00
//		Fri 16:30-23:50
//		Sat 02:00-06:00
//		Sat 10:00-24:00
//		Sun 01:00-04:00
//		Sun 10:00-20:00

        int result = processLongestSleepingTime();

        return result;

    }

    private int processLongestSleepingTime() {
        return 0;
    }

    private void processTimeOfDay(String s) {

        String day = s.substring(0, 3);

        String tod = s.substring(4);
        String[] todArr = tod.split("-");
        String start = todArr[0];
        String end = todArr[1];

        TimeOfDay todObj = new TimeOfDay(day, start, end);

        if ("Mon".equalsIgnoreCase(day)) {
            mon.sortedSet.add(todObj);
        } else if ("Tue".equalsIgnoreCase(day)) {
            tue.sortedSet.add(todObj);
        } else if ("Wed".equalsIgnoreCase(day)) {
            wed.sortedSet.add(todObj);
        } else if ("Thu".equalsIgnoreCase(day)) {
            thu.sortedSet.add(todObj);
        } else if ("Fri".equalsIgnoreCase(day)) {
            fri.sortedSet.add(todObj);
        } else if ("Sat".equalsIgnoreCase(day)) {
            sat.sortedSet.add(todObj);
        } else if ("Sun".equalsIgnoreCase(day)) {
            sun.sortedSet.add(todObj);
        }

    }

    class Meeting {
        String day;
        Set<TimeOfDay> sortedSet;
        Meeting next;

        Meeting(String day) {
            this.day = day;
            sortedSet = new TreeSet<>();
        }

        @Override
        public String toString() {
            StringBuffer buff = new StringBuffer();
            buff.append("{\n");
            buff.append("  \"dat\" : " + day + ",\n");
            buff.append("  \"list\" : " + sortedSet.toString() + "\n");
            buff.append("\n}");
            return buff.toString();
        }

    }

    class TimeOfDay implements Comparable<TimeOfDay> {

        int hrStart;
        int minStart;
        int hrEnd;
        int minEnd;

        public TimeOfDay(String day, String start, String end) {
            System.out.println(String.format("day: %s, start: %s, end: %s", day, start, end));

            String[] startArr = start.split(":");
            this.hrStart = Integer.parseInt(startArr[0]);
            this.minStart = Integer.parseInt(startArr[1]);

            String[] endArr = end.split(":");
            this.hrEnd = Integer.parseInt(endArr[0]);
            this.minEnd = Integer.parseInt(endArr[1]);
        }

        @Override
        public int compareTo(TimeOfDay tod) {
            if (this.hrStart > tod.hrStart) {
                return 1;
            } else if (this.hrStart < tod.hrStart) {
                return -1;
            } else {
                if (this.minStart > tod.minStart) {
                    return 1;
                } else if (this.minStart < tod.minStart) {
                    return -1;
                } else {
                    return 0;
                }
            }
        }

        @Override
        public String toString() {
//	        return ToStringBuilder.reflectionToString(this,
//          ToStringStyle.MULTI_LINE_STYLE);
//  return ToStringBuilder.reflectionToString(this,
//          ToStringStyle.DEFAULT_STYLE);
            StringBuffer buff = new StringBuffer();
            buff.append("\n  {\n");
            buff.append("    \"hrStart\" : " + hrStart + ",\n");
            buff.append("    \"minStart\" : " + minStart + ",\n");
            buff.append("    \"hrEnd\" : " + hrEnd + ",\n");
            buff.append("    \"minEnd\" : " + minEnd + "\n");
            buff.append("\n  }");
            return buff.toString();
        }

    }

    public static void main(String[] args) {
        LongestSleepingTime2 test = new LongestSleepingTime2();
        String S = "Sun 10:00-20:00\nFri 05:00-10:00\nFri 16:30-23:50\nSat 10:00-24:00\nSun 01:00-04:00\nSat 02:00-06:00\nTue 03:30-18:15\nTue 19:00-20:00\nWed 04:25-15:14\nWed 15:14-22:40\nThu 00:00-23:59\nMon 05:00-13:00\nMon 15:00-21:00";
        System.out.println(test.solution(S));
    }

}
