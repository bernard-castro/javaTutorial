package string;

import java.io.UnsupportedEncodingException;


public class CharSet {

    public static void main(String[] args) throws UnsupportedEncodingException {
        String s = "\u00A9\u2122\u2022\u00AE";
        System.out.println(s);

        String ascii = new String(s.getBytes(), "US-ASCII");
        System.out.println(ascii);
        String iso88591 = new String(s.getBytes(), "ISO-8859-1");
        System.out.println(iso88591);
        String utf8 = new String(s.getBytes(), "UTF-8");
        System.out.println(utf8);
        String utf16be = new String(s.getBytes(), "UTF-16BE");
        System.out.println(utf16be);
        String utf16le = new String(s.getBytes(), "UTF-16LE");
        System.out.println(utf16le);
        String utf16 = new String(s.getBytes(), "UTF-16");
        System.out.println(utf16);

        utf16 = new String("\u00A9".getBytes(), "UTF-16");
        System.out.println(utf16);

//        byte[] utf8 = new String(latin1, "ISO-8859-1").getBytes("UTF-8");

    }
}
