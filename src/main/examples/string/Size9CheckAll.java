package string;

import java.awt.Font;

import javax.swing.JLabel;

public class Size9CheckAll {

	public static void main(String[] args) {

        Font defaultFont = new Font("Verdana", Font.PLAIN, 9);
        JLabel label = new JLabel("");
        int curWidth = 0;

        float enAve = 0;
        float sum = 0;
        char[] enChars = new char[]{'C', 'h', 'e', 'c', 'k', ' ', 'A', 'l', 'l'};
        int ctr = 0;
        for (char enChar:enChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(new String(new char[]{enChar}));
            System.out.println(enChar + " en curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        enAve = sum/ctr;

        float jaAve = 0;
        sum = 0;
        char[] jaChars = new char[]{'\u3059', '\u3079', '\u3066', '\u30c1', '\u30a7', '\u30c3', '\u30af'};
        ctr = 0;
        for (char jaChar:jaChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(new String(new char[]{jaChar}));
            System.out.println(jaChar + " ja curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        jaAve = sum/ctr;

        float koAve = 0;
        sum = 0;
        char[] koChars = new char[]{'\ubaa8', '\ub450', ' ', '\uc120', '\ud0dd'};
        ctr = 0;
        for (char koChar:koChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(new String(new char[]{koChar}));
            System.out.println(koChar + " ko curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        koAve = sum/ctr;

        float chAve = 0;
        sum = 0;
        char[] chChars = new char[]{'\u5168', '\u90e8', '\u9009', '\u4e2d'};
        ctr = 0;
        for (char chChar:chChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(new String(new char[]{chChar}));
            System.out.println(chChar + " ch curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        chAve = sum/ctr;

        //KEXP_Resources.properties
        // en CHECK_ALL.TXT = Check All
        String enStr = new String(enChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(enStr);
        System.out.println(enStr + " en has " + enStr.length() + " chars times " + enAve + " = " + (enStr.length() * enAve) + " but curWidth is " + curWidth);
        //KEXP_Resources_ja.properties
        // ja CHECK_ALL.TXT = \u3059\u3079\u3066\u30c1\u30a7\u30c3\u30af
        String jaStr = new String(jaChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(jaStr);
        System.out.println(jaStr + " ja has " + jaStr.length() + " chars times " + jaAve + " = " + (jaStr.length() * jaAve) + " but curWidth is " + curWidth);
        //KEXP_Resources_ko.properties
        // ko CHECK_ALL.TXT = \ubaa8\ub450 \uc120\ud0dd
        String koStr = new String(koChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(koStr);
        System.out.println(koStr + " ko has " + koStr.length() + " chars times " + koAve + " = " + (koStr.length() * koAve) + " but curWidth is " + curWidth);
        //KEXP_Resources_zh_CN.properties
        // ch CHECK_ALL.TXT = \u5168\u90e8\u9009\u4e2d
        String chStr = new String(chChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(chStr);
        System.out.println(chStr + " ch has " + chStr.length() + " chars times " + chAve + " = " + (chStr.length() * chAve) + " but curWidth is " + curWidth);
	}
}
