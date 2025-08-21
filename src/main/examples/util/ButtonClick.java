package util;

import java.awt.*;
import java.util.Date;
import java.util.Random;
import random.RandomEx;

public class ButtonClick {

    public static void main(String[] args) throws AWTException {

        long timeDiff = 1000 * 60 * 60 * 4;
        long startTime = new Date().getTime();
        long loopTime = new Date().getTime();
        int wheelAmt = 10;
        Random random = new Random();
        Robot r = new Robot();
        Dimension size;

        while (loopTime - startTime < timeDiff) {
            System.out.print("startTime: " + startTime);
            System.out.println("loopTime: " + loopTime);

            size = Toolkit. getDefaultToolkit(). getScreenSize();
            int y = size.height;
            int x = size.width;

//            r.keyPress(KeyEvent.VK_F15);
//            r.keyRelease(KeyEvent.VK_F15);
            moveNow(r, random, x, y);
//            if (wheelAmt == 10) {
//                wheelAmt = -10;
//            } else {
//                wheelAmt = 10;
//            }
//            r.mouseWheel(wheelAmt);
            r.delay(10000);
            loopTime = new Date().getTime();
        }

    }

    private static void moveNow(Robot r, Random random, int x, int y) {
        for (int i = 0; i < 5; i++) {
            r.mouseMove(random.nextInt(20, x-20), random.nextInt(20, y-20));
            r.delay(2000);
        }
    }

}
