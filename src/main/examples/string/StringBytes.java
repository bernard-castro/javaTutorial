package string;

import java.io.UnsupportedEncodingException;

public class StringBytes {

    public static void main(String[] args) {
        String hello = "hello there";
        byte[] binary = hello.getBytes();
        System.out.println(binary.length);
        for (int i = 0; i < binary.length; i++) {
            System.out.println(binary[i]);
            System.out.println((char)binary[i]);
        }
        System.out.println(new String(binary));
        try {
            byte[]b = "test".getBytes("UTF-8");
            System.out.println("b.length: " + b.length);
            b = "test".getBytes("UTF-16");
            System.out.println("b.length: " + b.length);
        } catch (UnsupportedEncodingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
