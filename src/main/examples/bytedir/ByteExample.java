package bytedir;

import java.util.BitSet;

public class ByteExample {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		byte b = 127;
		System.out.println(b);
		b = (byte)128;
		System.out.println(b);
		b = -116;
		int ch = (int) b;
		System.out.println(ch);
	}

}
