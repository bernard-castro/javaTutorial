package string;

public class StringSplit {

	public static void main(String[] args) {
		String s = "bernar.castro@bhn.com#4152223333%%123456789##Y";
		String[] strArr1 = s.split("%%");
		System.out.println("strArr1.length: " + strArr1.length);
		for (int i = 0; i < strArr1.length; i++) {
			System.out.println("strArr1[" + i + "]: " + strArr1[i]);
			String[] strArr2 = strArr1[i].split("#");
			System.out.println("strArr2.length: " + strArr2.length);
			for (int j = 0; j < strArr2.length; j++) {
				System.out.println("strArr2[" + j + "]: " + strArr2[j]);
			}
		}
	}
}
