package util;

import java.awt.AWTException;
import java.awt.Robot;
import java.util.Date;

public class ButtonClick {

    public static void main(String[] args) throws AWTException {

        long timeDiff = 1000 * 60 * 60 * 10;
        long startTime = new Date().getTime();
        long loopTime = new Date().getTime();
        int wheelAmt = 10;

        boolean flag = false;

        while (loopTime - startTime < timeDiff) {
            System.out.print("startTime: " + startTime);
            System.out.println("loopTime: " + loopTime);

            Robot r = new Robot();
//            r.keyPress(KeyEvent.VK_F15);
//            r.keyRelease(KeyEvent.VK_F15);
            if (flag) {
                flag = false;
                r.mouseMove(500, 500);
            } else {
                flag = true;
                r.mouseMove(400, 400);
            }
//            if (wheelAmt == 10) {
//                wheelAmt = -10;
//            } else {
//                wheelAmt = 10;
//            }
//            r.mouseWheel(wheelAmt);
            r.delay(60000);
            loopTime = new Date().getTime();
        }

    }

}
