package japanese;

import java.awt.*;
import javax.swing.*;
import javax.swing.text.*;

public class KatakanaInputFilter extends DocumentFilter {

    private static final int LOW_KATAKANA_RANGE = 0x30A0;

    private static final int LOW_HALF_KATAKANA_RANGE = 0xFF66;

    private static final int HIGH_HALF_KATAKANA_RANGE = 0xFFEE;

    private static final int LOW_HIRAGANA_RANGE = 0x3041;

    public KatakanaInputFilter() {
        super();
    }

    /**
     * @param args
     */
    static void main(String[] args) {
        Runnable runner = new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Katakana Input Filter");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setLayout(new GridLayout(2, 2));

                frame.add(new JLabel("Text"));
                JTextField textFieldOne = new JTextField();
                Document textDocOne = textFieldOne.getDocument();
                DocumentFilter filterOne = new KatakanaInputFilter();
                ((AbstractDocument) textDocOne).setDocumentFilter(filterOne);
                textFieldOne.setDocument(textDocOne);
                frame.add(textFieldOne);

                frame.setSize(250, 90);
                frame.setVisible(true);
            }
        };
        EventQueue.invokeLater(runner);
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text,
                        AttributeSet attrs) throws BadLocationException {
        super.replace(fb, offset, length, validateString(text, offset), null);
    }

    @Override
    public void remove(FilterBypass fb, int offset, int length)
            throws BadLocationException {
        super.remove(fb, offset, length);
    }

    // @Override
    public void insertString(FilterBypass fb, int offset, String string,
                             AttributeSet attr) throws BadLocationException {

        String newString = "";
        for (int i = 0; i < string.length(); i++) {
            int unicodePoint = string.codePointAt(i);
            newString += String.format("[%x] ", unicodePoint);
        }
        String oldString = "";
        int len = fb.getDocument().getLength();
        if (len > 0) {
            String fbText = fb.getDocument().getText(0, len);
            for (int i = 0; i < len; i++) {
                int unicodePoint = fbText.codePointAt(i);
                oldString += String.format("[%x] ", unicodePoint);
            }
        }
        System.out.format("insertString %s into %s at location %d\n",
                newString, oldString, offset);

        super.insertString(fb, offset, validateString(string, offset), attr);

        len = fb.getDocument().getLength();
        if (len > 0) {
            String fbText = fb.getDocument().getText(0, len);
            for (int i = 0; i < len; i++) {
                int unicodePoint = fbText.codePointAt(i);
                oldString += String.format("[%x] ", unicodePoint);
            }
        }
        System.out.format("document changed to %s\n\n", oldString);

    }

    public String validateString(String text, int offset) {
        if (text == null) {
            return "";
        }

        String validText = "";

        for (int i = 0; i < text.length(); i++) {
            int unicodePoint = text.codePointAt(i);
            boolean acceptChar = false;
            if (unicodePoint < LOW_KATAKANA_RANGE) {
                acceptChar = (unicodePoint >= 0x30 && unicodePoint <= 0x7a)
                        && (unicodePoint <= 0x3a || unicodePoint >= 0x41)
                        && (unicodePoint <= 0x59 || unicodePoint >= 0x61);
            } else {
                acceptChar = (unicodePoint < LOW_HALF_KATAKANA_RANGE || unicodePoint > HIGH_HALF_KATAKANA_RANGE)
                        && (unicodePoint < LOW_HIRAGANA_RANGE || unicodePoint > LOW_HIRAGANA_RANGE);
            }
            if (acceptChar) {
                System.out.format("     Accepted code point = %x\n",
                        unicodePoint);
                validText += text.charAt(i);
            } else {
                System.out.format("     Rejected code point = %x\n",
                        unicodePoint);
            }
        }
        String newString = "";
        for (int i = 0; i < validText.length(); i++) {
            int unicodePoint = validText.codePointAt(i);
            newString += String.format("[%x] ", unicodePoint);
        }
        System.out.format("ValidatedString = %s\n", newString);
        return validText;
    }
}
