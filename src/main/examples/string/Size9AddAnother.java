package string;

import java.awt.*;
import javax.swing.*;

public class Size9AddAnother {

    static void main(String[] args) {

        Font defaultFont = new Font("Verdana", Font.PLAIN, 9);
        JLabel label = new JLabel("");
        int curWidth = 0;

        float enAve = 0;
        float sum = 0;
        char[] enChars = new char[]{'A', 'd', 'd', ' ', 'A', 'n', 'o', 't', 'h', 'e', 'r'};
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
        char[] jaChars = new char[]{'\u4ed6', '\u306e', '\u9805', '\u76ee', '\u3092', '\u8ffd', '\u52a0'};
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
        char[] koChars = new char[]{'\ub2e4', '\ub978', ' ', '\ud56d', '\ubaa9', ' ', '\ucd94', '\uac00'};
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
        char[] chChars = new char[]{'\u6dfb', '\u52a0', '\u53e6', '\u4e00', '\u4e2a'};
        ctr = 0;
        for (char chChar : chChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(String.valueOf(chChar));
            System.out.println(chChar + " ch curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        chAve = sum / ctr;

        //KEXP_Resources.properties
        // en ADD_ANOTHER.TXT = Add Another
        String enStr = new String(enChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(enStr);
        System.out.println(enStr + " en has " + enStr.length() + " chars times " + enAve + " = " + (enStr.length() * enAve) + " but curWidth is " + curWidth);
        //KEXP_Resources_ja.properties
        // ja ADD_ANOTHER.TXT = \u4ed6\u306e\u9805\u76ee\u3092\u8ffd\u52a0
        String jaStr = new String(jaChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(jaStr);
        System.out.println(jaStr + " ja has " + jaStr.length() + " chars times " + jaAve + " = " + (jaStr.length() * jaAve) + " but curWidth is " + curWidth);
        //KEXP_Resources_ko.properties
        // ko ADD_ANOTHER.TXT = \ub2e4\ub978 \ud56d\ubaa9 \ucd94\uac00
        String koStr = new String(koChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(koStr);
        System.out.println(koStr + " ko has " + koStr.length() + " chars times " + koAve + " = " + (koStr.length() * koAve) + " but curWidth is " + curWidth);
        //KEXP_Resources_zh_CN.properties
        // ch ADD_ANOTHER.TXT = \u6dfb\u52a0\u53e6\u4e00\u4e2a
        String chStr = new String(chChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(chStr);
        System.out.println(chStr + " ch has " + chStr.length() + " chars times " + chAve + " = " + (chStr.length() * chAve) + " but curWidth is " + curWidth);
    }
}
