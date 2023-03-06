package string;

import java.awt.Font;

import javax.swing.JLabel;

public class Size9Reset {

	public static void main(String[] args) {

        Font defaultFont = new Font("Verdana", Font.PLAIN, 9);
        JLabel label = new JLabel("");
        int curWidth = 0;

        float enAve = 0;
        float sum = 0;
        char[] enChars = new char[]{'R','e','s','e','t'};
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
        char[] jaChars = new char[]{'\u30ea','\u30bb','\u30c3','\u30c8'};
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
        char[] koChars = new char[]{'\uc7ac','\uc124','\uc815'};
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
        char[] chChars = new char[]{'\u91cd','\u7f6e'};
        ctr = 0;
        for (char chChar:chChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(new String(new char[]{chChar}));
            System.out.println(chChar + " ch curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        chAve = sum/ctr;

        //KEXP_Resources.properties
        // en RESET.TXT = Reset
        String enStr = new String(enChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(enStr);
        System.out.println(enStr + " en has " + enStr.length() + " chars times " + enAve + " = " + (enStr.length() * enAve) + " but curWidth is " + curWidth);
        //KEXP_Resources_ja.properties
        // ja RESET.TXT = \u30ea\u30bb\u30c3\u30c8
        String jaStr = new String(jaChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(jaStr);
        System.out.println(jaStr + " ja has " + jaStr.length() + " chars times " + jaAve + " = " + (jaStr.length() * jaAve) + " but curWidth is " + curWidth);
        //KEXP_Resources_ko.properties
        // ko RESET.TXT = \uc7ac\uc124\uc815
        String koStr = new String(koChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(koStr);
        System.out.println(koStr + " ko has " + koStr.length() + " chars times " + koAve + " = " + (koStr.length() * koAve) + " but curWidth is " + curWidth);
        //KEXP_Resources_zh_CN.properties
        // ch RESET.TXT = \u91cd\u7f6e
        String chStr = new String(chChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(chStr);
        System.out.println(chStr + " ch has " + chStr.length() + " chars times " + chAve + " = " + (chStr.length() * chAve) + " but curWidth is " + curWidth);
	}
}
