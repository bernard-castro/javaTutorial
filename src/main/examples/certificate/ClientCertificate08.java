package certificate;
import java.io.ByteArrayInputStream;
import java.security.KeyStore;
public class ClientCertificate08 {

    String lookupTable = "0123456789ABCDFGHJKLMNPQRSTVWXYZ";
    public KeyStore decodeKeyStore(String string, char[] password) {
        try {
            byte[] bytes = decode(string);
            ByteArrayInputStream in = new ByteArrayInputStream(bytes);
            KeyStore keyStore = KeyStore.getInstance("PKCS12");
            keyStore.load(in, password);
            in.close();
            return keyStore;
        } catch (Exception e) {
            throw new RuntimeException("Unable to decode the PKCS12 keystore.", e);
        }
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
