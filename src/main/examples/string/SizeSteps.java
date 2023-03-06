package string;

import java.awt.Font;

import javax.swing.JLabel;

public class SizeSteps {

	public static void main(String[] args) {
//		Font fonts[] = GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts();
//		for (Font font: fonts) {
//			System.out.println(font.getFontName());
//		}


        Font defaultFont = new Font("Dialog", Font.PLAIN, 12);
        JLabel label = new JLabel("");
        int curWidth = 0;

        float enAve = 0;
        float sum = 0;
        char[] enChars = new char[]{'S', 't', 'e', 'p', 's', ':'};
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
        char[] jaChars = new char[]{'\u30b9', '\u30c6', '\u30c3', '\u30d7', ':'};
        ctr = 0;
        for (char jaChar:jaChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(new String(new char[]{jaChar}));
            System.out.println(jaChar + " ja curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        jaAve = sum/ctr;

        float ruAve = 0;
        sum = 0;
        char[] ruChars = new char[]{'\u042d', '\u0442', '\u0430', '\u043f', '\u044b', ':'};
        ctr = 0;
        for (char ruChar:ruChars) {
            curWidth = label.getFontMetrics(defaultFont).stringWidth(new String(new char[]{ruChar}));
            System.out.println(ruChar + " ru curWidth: " + curWidth);
            sum += curWidth;
            ctr++;
        }
        ruAve = sum/ctr;

        // en STEPS_PROMPT.TXT = Steps:
        String enStr = new String(enChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(enStr);
        System.out.println(enStr + " en has " + enStr.length() + " chars times " + enAve + " = " + (enStr.length() * enAve) + " but curWidth is " + curWidth);
		// ja STEPS_PROMPT.TXT = \u30b9\u30c6\u30c3\u30d7:
        String jaStr = new String(jaChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(jaStr);
        System.out.println(jaStr + " ja has " + jaStr.length() + " chars times " + jaAve + " = " + (jaStr.length() * jaAve) + " but curWidth is " + curWidth);
        // ru STEPS_PROMPT.TXT = \u042d\u0442\u0430\u043f\u044b:
        String ruStr = new String(ruChars);
        curWidth = label.getFontMetrics(defaultFont).stringWidth(ruStr);
        System.out.println(ruStr + " ru has " + ruStr.length() + " chars times " + ruAve + " = " + (ruStr.length() * ruAve) + " but curWidth is " + curWidth);
	}
}
