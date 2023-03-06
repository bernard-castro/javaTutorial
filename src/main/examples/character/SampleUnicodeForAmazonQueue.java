package character;

public class SampleUnicodeForAmazonQueue {

    public static void main(String[] args) {
//        System.out.println("\u0009");
//        //System.out.println("\u0000");
//        System.out.println("\u0020");
//        System.out.println("\uD7FF");
//        System.out.println("\uE000");
//        System.out.println("\uFFFD");
        //#x9 | #xA | #xD | [#x20 to #xD7FF] | [#xE000 to #xFFFD] | [#x10000 to #x10FFFF]    
        
        String alphaNumeric = " abcdefghijklmnopqrstuvwxyz 0123456789 ABCDEFGHIJKLMNOPQRSTUVWXYZ ";
        String aLongString = "";
        for (int i = 0; i < 131075;i++) {
            int idx = (int) (Math.random()*alphaNumeric.length());
//            System.out.println(idx);
            aLongString += alphaNumeric.charAt(idx);
        }
        System.out.println(aLongString);
    }
}
