package hexa;

public class ByteUtil {

   	public static int byteArrayToInt(byte[] b, int offset) {
   		int value = 0;
   		int shift = 0;

   		for (int index = 0; index < b.length; index++) {
   			shift = (b.length - 1 - index) * 8;
   			value += (b[index + offset] & 0x000000FF) << shift;
   		}
   		return value;
   	}

   	public static byte[] intToByteArray(int number, int length) {
   		byte b[] = new byte[length];

   		for (int i = 0, shift = (length - 1) * 8; i < length; i++, shift -= 8) {
   			b[i] = (byte) (0xFF & (number >> shift));
   		}
   		return b;
   	}

}
