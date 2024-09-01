package robot;

import java.awt.Robot;
import java.time.LocalDateTime;
import java.util.Random;

/*
--cd C:\Users\Nard.Loyola-PC\Google Drive\java\tutorial\src\main\examples\bot
--\development\java\jdk1.8.0_112\bin\javac MouseMover.java
--java -cp "C:\Users\Nard.Loyola-PC\Google Drive\java\tutorial\src\main\examples" bot.MouseMover

java -cp "C:\development\eclipse-workspace\tutorial\target\classes" bot.MouseMover
 */

public class MouseMover {
	public static final int SLEEP_SECONDS = 3000000; // 50 mins
	public static final int MAX_Y = 800;
	public static final int MAX_X = 800;

	public static void main(String... args) throws Exception {
		LocalDateTime startTime = LocalDateTime.now();
		LocalDateTime loopTime = LocalDateTime.now();

		Robot robot = new Robot();
		Random random = new Random();

		System.out.println("startTime: " + startTime);

		while (true) {
			System.out.println("\tloopTime: " + loopTime);
			robot.mouseMove(random.nextInt(MAX_X), random.nextInt(MAX_Y));
			Thread.sleep(SLEEP_SECONDS);
			loopTime = LocalDateTime.now();
		}
	}
}
