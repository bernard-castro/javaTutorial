package certificate;

import java.security.SecureRandom;

public class ClientCertificate02 {

    static private SecureRandom generator = new SecureRandom();

    static public byte[] generateRandomBytes(int numberOfBytes) {
        byte[] result = new byte[numberOfBytes];
        generator.nextBytes(result);
        return result;
    }

}
