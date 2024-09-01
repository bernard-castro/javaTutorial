package string;


public class SubStringEx {

    public static void main(String[] args) {
        String firstFourDigits = "123456";
        if (firstFourDigits.length() > 4) {
            firstFourDigits = firstFourDigits.substring(0,4);
        }
        System.out.println(firstFourDigits);

        String str = "abcde";
        System.out.println(str.substring(0, 0));
        System.out.println(str.substring(0, 1));
        System.out.println(str.substring(0, 2));
        System.out.println(str.substring(0, 3));
        System.out.println(str.substring(0, 4));
        System.out.println(str.substring(0, 5));

        String strGuid = "http://apli.com/12345";

		strGuid = strGuid.substring(strGuid.lastIndexOf("/") + 1);
        System.out.println(strGuid);

    }

}
