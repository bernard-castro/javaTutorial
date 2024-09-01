package random;

import java.util.Random;


public class RandomNumberGenerator {

    public static void main(String[] args) {
        for (int i = 0 ; i < 1000 ; i++) {
            Random randomGenerator = new Random();
            int number = randomGenerator.nextInt(9999);
            String intStr = new Integer(number).toString();
            while (intStr.length() <5) {
                intStr = "0" + intStr;
            }
            System.out.println("intStr: " + intStr);
        }

    }

}
