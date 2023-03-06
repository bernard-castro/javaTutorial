package string;

public class StringSplit2 {

	public static void main(String[] args) {
		String s = "bernar.castro@bhn.com,4152223333,123456789,null,Y,null,null";
		String[] strArr1 = s.split(",");
        System.out.println("strArr1.length: " + strArr1.length);
		for (String s1 : strArr1) {
            System.out.println("\"" + s1.trim() + "\"");
		}
        s = "bernar.castro@bhn.com,,123456789,null,Y,null,null";
        String[] strArr2 = s.split(",");
        System.out.println("strArr2.length: " + strArr2.length);
        for (String s2 : strArr2) {
            System.out.println("\"" + s2.trim() + "\"");
        }
	}
}
