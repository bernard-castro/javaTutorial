package com.workbridge.string;


public class StringIsRotation {

    public static void main(String[] args) {
        String s1 = "StrutsHibernateJavaJ2ee";
        String s2 = "J2eeStrutsHibernateJava";
        //String s3 = "HibernateJavaJ2eeStruts";

        System.out.println(isRotation(s1, s2));
        
    }

    /*
     *  Check if one string is a rotation of other string
     */
    private static boolean isRotation(String s1, String s2) {

        if (s1.length() == s2.length()) {
//            boolean isRotn = (s2.concat(s2).indexOf(s1) != -1);
            boolean isRotn = s2.concat(s2).contains(s1);
            return isRotn;
        } else { 
            return false;
        }
    }

}
