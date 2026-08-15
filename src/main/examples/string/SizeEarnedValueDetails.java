package string;

import java.awt.*;
import javax.swing.*;

public class SizeEarnedValueDetails {

    static void main(String[] args) {

        Font defaultFont = new Font("Verdana", Font.PLAIN, 11);
        JLabel label = new JLabel("");
        int curWidth = 0;

        float enAve = 0;
        float sum = 0;
        char[] enChars = new char[]{'E', 'a', 'r', 'n', 'e', 'd', ' ', 'V', 'a', 'l', 'u', 'e', ' ', 'D', 'e', 't', 'a', 'i', 'l', 's'};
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
        char[] jaChars = new char[]{'\u30a2', '\u30fc', '\u30f3', '\u30c9', ' ', '\u30d0', '\u30ea', '\u30e5', '\u30fc', '\u306e', '\u8a73', '\u7d30'};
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
        char[] koChars = new char[]{'\ud68d', '\ub4dd', ' ', '\uac00', '\uce58', ' ', '\uc138', '\ubd80', ' ', '\uc0ac', '\ud56d'};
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
        char[] chChars = new char[]{'\u6323', '\u503c', '\u8be6', '\u7ec6', '\u4fe1', '\u606f'};
        ctr = 0;
        for (char chChar : chChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(String.valueOf(chChar));
            System.out.println(chChar + " ch curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        chAve = sum / ctr;

        // en EARNED_VALUE_DETAILS.TXT = Earned Value Details
        String enStr = new String(enChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(enStr);
        System.out.println(enStr + " en has " + enStr.length() + " chars times " + enAve + " = " + (enStr.length() * enAve) + " but curWidth is " + curWidth);
        // ja EARNED_VALUE_DETAILS.TXT = \u30a2\u30fc\u30f3\u30c9 \u30d0\u30ea\u30e5\u30fc\u306e\u8a73\u7d30
        String jaStr = new String(jaChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(jaStr);
        System.out.println(jaStr + " ja has " + jaStr.length() + " chars times " + jaAve + " = " + (jaStr.length() * jaAve) + " but curWidth is " + curWidth);
        // ko EARNED_VALUE_DETAILS.TXT = \ud68d\ub4dd \uac00\uce58 \uc138\ubd80 \uc0ac\ud56d
        String koStr = new String(koChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(koStr);
        System.out.println(koStr + " ko has " + koStr.length() + " chars times " + koAve + " = " + (koStr.length() * koAve) + " but curWidth is " + curWidth);
        // ch EARNED_VALUE_DETAILS.TXT = \u6323\u503c\u8be6\u7ec6\u4fe1\u606f
        String chStr = new String(chChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(chStr);
        System.out.println(chStr + " ch has " + chStr.length() + " chars times " + chAve + " = " + (chStr.length() * chAve) + " but curWidth is " + curWidth);
    }
}
