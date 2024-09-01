package dateandtime;

import java.io.IOException;

import org.apache.commons.lang3.time.StopWatch;

public class StopWatchTest1 {

	public static void main(String[] args) throws IOException {

		StopWatch stopWatch = new StopWatch();

		System.out.println("STARTING STOPWATCH");
		stopWatch.start();

		sleep(1002);

		System.out.println("STOPPING STOPWATCH");
		stopWatch.stop();
		System.out.println("stopWatch: " + stopWatch);
		System.out.println("stopWatch.getTime(): " + stopWatch.getTime());
		String timeStr = getTime(stopWatch.getTime());
		System.out.println("timeStr: " + timeStr);
	}

	private static String getTime(long time) {
		String timeStr = null;
		if (time >= 60000) {
			long mins = time /60000;
			long sec = time % 60000;
			timeStr = mins + " min/s and " + sec + " second/s";
		} else if (time < 60000 && time >= 1000) {
			long sec = time / 1000;
			long millisec = time % 1000;
			timeStr = sec + " second/s and " + millisec + " millisecond/s";
		} else {
			timeStr = time + " millisecond/s";
		}
		return timeStr;
	}

	public static void sleep(long millisec) {
		System.out.println(millisec + " milliseconds goes by");
		try {
			Thread.sleep(millisec);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
