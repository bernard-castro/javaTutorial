package certificate;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.security.KeyStore;
public class ClientCertificate13 {
    public static void main(String[] args) throws IOException {
        byte[] bytes = generateRandomBytes(5);  // corresponds to 8 characters
        String password = encode(bytes);
        File pwFile = new File(".", "client.pw");
        new FileWriter(pwFile).append(password).close();
        System.out.println("Certificate Password: " + password + " stored in " + pwFile);
        String certificateDetailsPrivateKey = "6210Z3H2041L10HG903";
        KeyStore keyStore = decodeKeyStore(certificateDetailsPrivateKey, password.toCharArray());
        File keyStoreFile = new File(".", "client.p12");
        saveKeyStore(keyStoreFile, keyStore, password.toCharArray());
    }
    static public byte[] generateRandomBytes(int numberOfBytes) {return null;}
    static public String encode(byte[] bytes) {return "";}
    static public KeyStore decodeKeyStore(String string, char[] password) {return null;}
    static public void saveKeyStore(File pkcs12File, KeyStore keyStore, char[] password) {}

}
