package string;

import java.awt.*;
import javax.swing.*;

public class SizeMakeACopy {

    static void main(String[] args) {

        Font defaultFont = new Font("Verdana", Font.PLAIN, 11);
        JLabel label = new JLabel("");
        int curWidth = 0;

        float enAve = 0;
        float sum = 0;
        char[] enChars = new char[]{'M', 'a', 'k', 'e', ' ', 'a', ' ', 'C', 'o', 'p', 'y'};
        int ctr = 0;
        for (char enChar : enChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(String.valueOf(enChar));
            System.out.println(enChar + " en curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        enAve = sum / ctr;

        float jaAve = 0;
        sum = 0;
        char[] jaChars = new char[]{'\u30b3', '\u30d4', '\u30fc', '\u306e', '\u4f5c', '\u6210'};
        ctr = 0;
        for (char jaChar : jaChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(String.valueOf(jaChar));
            System.out.println(jaChar + " ja curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        jaAve = sum / ctr;

        float koAve = 0;
        sum = 0;
        char[] koChars = new char[]{'\ubcf5', '\uc0ac', '\ubcf8', ' ', '\ub9cc', '\ub4e4', '\uae30'};
        ctr = 0;
        for (char koChar : koChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(String.valueOf(koChar));
            System.out.println(koChar + " ko curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        koAve = sum / ctr;

        float chAve = 0;
        sum = 0;
        char[] chChars = new char[]{'\u521b', '\u5efa', '\u526f', '\u672c'};
        ctr = 0;
        for (char chChar : chChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(String.valueOf(chChar));
            System.out.println(chChar + " ch curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        chAve = sum / ctr;

        // en MAKE_COPY.TXT = Make a Copy
        String enStr = new String(enChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(enStr);
        System.out.println(enStr + " en has " + enStr.length() + " chars times " + enAve + " = " + (enStr.length() * enAve) + " but curWidth is " + curWidth);
        // ja MAKE_COPY.TXT = \u30b3\u30d4\u30fc\u306e\u4f5c\u6210
        String jaStr = new String(jaChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(jaStr);
        System.out.println(jaStr + " ja has " + jaStr.length() + " chars times " + jaAve + " = " + (jaStr.length() * jaAve) + " but curWidth is " + curWidth);
        // ko MAKE_COPY.TXT = \ubcf5\uc0ac\ubcf8 \ub9cc\ub4e4\uae30
        String koStr = new String(koChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(koStr);
        System.out.println(koStr + " ko has " + koStr.length() + " chars times " + koAve + " = " + (koStr.length() * koAve) + " but curWidth is " + curWidth);
        // ch MAKE_COPY.TXT = \u521b\u5efa\u526f\u672c
        String chStr = new String(chChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(chStr);
        System.out.println(chStr + " ch has " + chStr.length() + " chars times " + chAve + " = " + (chStr.length() * chAve) + " but curWidth is " + curWidth);
    }
}
