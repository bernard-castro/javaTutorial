package string;

import java.awt.*;
import javax.swing.*;

public class SizeAddContent {

    static void main(String[] args) {

        Font defaultFont = new Font("Verdana", Font.PLAIN, 11);
        JLabel label = new JLabel("");
        int curWidth = 0;

        float enAve = 0;
        float sum = 0;
        char[] enChars = new char[]{'A', 'd', 'd', ' ', 'C', 'o', 'n', 't', 'e', 'n', 't'};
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
        char[] jaChars = new char[]{'\u30b3', '\u30f3', '\u30c6', '\u30f3', '\u30c4', '\u306e', '\u8ffd', '\u52a0'};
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
        char[] koChars = new char[]{'\ub0b4', '\uc6a9', ' ', '\ucd94', '\uac00'};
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
        char[] chChars = new char[]{'\u6dfb', '\u52a0', '\u5185', '\u5bb9'};
        ctr = 0;
        for (char chChar : chChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(String.valueOf(chChar));
            System.out.println(chChar + " ch curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        chAve = sum / ctr;

        //KPFX_Resources.properties
        // en SCEN_ADD_CONTENT_BUTTON_CAP.TXT = Add Content
        String enStr = new String(enChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(enStr);
        System.out.println(enStr + " en has " + enStr.length() + " chars times " + enAve + " = " + (enStr.length() * enAve) + " but curWidth is " + curWidth);
        //KPFX_Resources_ja.properties
        // ja SCEN_ADD_CONTENT_BUTTON_CAP.TXT = \u30b3\u30f3\u30c6\u30f3\u30c4\u306e\u8ffd\u52a0
        String jaStr = new String(jaChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(jaStr);
        System.out.println(jaStr + " ja has " + jaStr.length() + " chars times " + jaAve + " = " + (jaStr.length() * jaAve) + " but curWidth is " + curWidth);
        //KPFX_Resources_ko.properties
        // ko SCEN_ADD_CONTENT_BUTTON_CAP.TXT = \ub0b4\uc6a9 \ucd94\uac00
        String koStr = new String(koChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(koStr);
        System.out.println(koStr + " ko has " + koStr.length() + " chars times " + koAve + " = " + (koStr.length() * koAve) + " but curWidth is " + curWidth);
        //KPFX_Resources_zh_CN.properties
        // ch SCEN_ADD_CONTENT_BUTTON_CAP.TXT = \u6dfb\u52a0\u5185\u5bb9
        String chStr = new String(chChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(chStr);
        System.out.println(chStr + " ch has " + chStr.length() + " chars times " + chAve + " = " + (chStr.length() * chAve) + " but curWidth is " + curWidth);
    }
}
