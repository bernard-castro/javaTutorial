package certificate;
import java.security.KeyStore;
public class ClientCertificate09 {

    void encodeLastByte(byte last, int byteIndex, StringBuffer output) {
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

    String lookupTable = "0123456789ABCDFGHJKLMNPQRSTVWXYZ";

    KeyStore decodeKeyStore(String string, char[] password) {
        return null;
    }
    byte[] decode(String base32) {
        return null;
    }
    int numberOfBytesNeeded(int numberOfCharacters) {
        return 0;
    }
    byte lookup(char character) {
        byte chunk = (byte) lookupTable.indexOf((int) character);
        return chunk;
    }
    void decodeCharacter(byte chunk, int characterIndex, byte[] bytes, int index) {}
    void decodeLastCharacter(byte chunk, int characterIndex, byte[] bytes, int index) {}

}
