package hexa;

public class HexaOutput {

	public static void main(String[] args) {
		System.out.println("\"" + '\u0000' + "\"");
		System.out.println("\"" + '\u0007' + "\"");
		System.out.println("\"" + '\u0020' + "\"");
		System.out.println("\"" + '\u0006' + "\"");
		char c = '\u0006';
		String s = new String(new char[]{c});
		System.out.println("s: \"" + s + "\"");
		System.out.println("c: \"" + (int)c + "\"");
		System.out.println("s.valueOf(c): \"" + s.valueOf(c) + "\"");
		byte[] b = s.getBytes();

		int i = 92;
		System.out.println("Integer.toHexString: " + i + ": " + Integer.toHexString( 0x10000 | i ).substring(1));

//		char[] cArr = new char[]{'\u0061', '\u0005'};
		char[] cArr = new char[]{'\u0060', '\u0006'};
		String s2 = new String(cArr);
		System.out.println("s2: "+ s2);
		System.out.println("s2.length(): "+ s2.length());
		System.out.println("s2.charAt(0): "+ s2.charAt(0));
		System.out.println("s2.charAt(1): "+ s2.charAt(1));
		System.out.println("(int) s2.charAt(0): "+ (int) s2.charAt(0));
		System.out.println("(int) s2.charAt(1): "+ (int) s2.charAt(1));
	}
}
