package certificate;

import java.io.IOException;

public class ClientCertificateEncode {

    public static void main(String[] args) throws IOException {
        byte[] bytes = new byte[]{96, -57, -92, 70, -25};
        for (int i =0 ; i < bytes.length; i++) {
            System.out.print(", " + bytes[i]);
        }
        System.out.println("");
        String password = encode(bytes, "");
        System.out.println("password: " + password);

    }

    /**
     * This utility method takes a byte array and returns the corresponding base32 encoding of the bytes
     * padded at the beginning of each line by the specified amount of padding.
     *
     * @param bytes The byte array to be encoded.
     * @param pad The amount of padding to be prepended to each line of output.
     * @return The base 32 encoding of the specified byte array.
     */
    static public String encode(byte[] bytes, String pad) {
        StringBuffer result = new StringBuffer();
        int length = bytes.length;
        if (length == 0) return "";  // empty byte array
        encodeBytes(bytes[0], bytes[0], 0, result);
        for (int i = 1; i < length; i++) {
            if (i % 50 == 0) {  // format to padded 80 character blocks
                result.append("\n");
                result.append(pad);
            }
            encodeBytes(bytes[i - 1], bytes[i], i, result);
        }
        encodeLastByte(bytes[length - 1], length - 1, result);
        return result.toString();
    }

    // offset:    0        1        2        3        4        0
    // byte:  00000111|11222223|33334444|45555566|66677777|...
    // mask:   F8  07  C0 3E  01 F0  0F 80  7C 03  E0  1F   F8  07
    static private void encodeBytes(byte previous, byte current, int byteIndex, StringBuffer output) {
        int chunk;
        int offset = byteIndex % 5;
        switch (offset) {
            case 0:
                chunk = ((current & 0xF8) >>> 3);
                output.append(lookupTable.charAt(chunk));
                break;
            case 1:
                chunk = (((previous & 0x07) << 2) | ((current & 0xC0) >>> 6));
                output.append(lookupTable.charAt(chunk));
                chunk = ((current & 0x3E) >>> 1);
                output.append(lookupTable.charAt(chunk));
                break;
            case 2:
                chunk = (((previous & 0x01) << 4) | ((current & 0xF0) >>> 4));
                output.append(lookupTable.charAt(chunk));
                break;
            case 3:
                chunk = (((previous & 0x0F) << 1) | ((current & 0x80) >>> 7));
                output.append(lookupTable.charAt(chunk));
                chunk = ((current & 0x7C) >>> 2);
                output.append(lookupTable.charAt(chunk));
                break;
            case 4:
                chunk = (((previous & 0x03) << 3) | ((current & 0xE0) >>> 5));
                output.append(lookupTable.charAt(chunk));
                chunk = (current & 0x1F);
                output.append(lookupTable.charAt(chunk));
                break;
        }
    }


    // same as normal, but pad with 0's in "next" byte
    // case:      0        1        2        3        4
    // byte:  xxxxx111|00xxxxx3|00004444|0xxxxx66|00077777|...
    // mask:   F8  07  C0 3E  01 F0  0F 80  7C 03  E0  1F
    static private void encodeLastByte(byte last, int byteIndex, StringBuffer output) {
        int chunk;
        int offset = byteIndex % 5;
        switch (offset) {
            case 0:
                chunk = ((last & 0x07) << 2);
                output.append(lookupTable.charAt(chunk));
                break;
            case 1:
                chunk = ((last & 0x01) << 4);
                output.append(lookupTable.charAt(chunk));
                break;
            case 2:
                chunk = ((last & 0x0F) << 1);
                output.append(lookupTable.charAt(chunk));
                break;
            case 3:
                chunk = ((last & 0x03) << 3);
                output.append(lookupTable.charAt(chunk));
                break;
            case 4:
                break;
        }
    }

    // eliminate 4 vowels ("E", "I", "O", "U") to reduce confusion with
    // 0 and O, 1 and I; and reduce the likelihood of *actual*
    // (potentially offensive) words from being generated
    static final String lookupTable = "0123456789ABCDFGHJKLMNPQRSTVWXYZ";

}
