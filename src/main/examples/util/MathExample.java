package util;

public class MathExample {
    public static void main(String[] args) {
        String registeredPhone = "925" + (int)(Math.random()*9999999);
        System.out.println("registeredPhone: " + registeredPhone);
        String registeredZip = "" + (int)(Math.random()*99999);
        System.out.println("registeredZip: " + registeredZip);
    }
}