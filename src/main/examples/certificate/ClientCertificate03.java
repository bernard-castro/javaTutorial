package certificate;

import java.io.File;
import java.io.FileOutputStream;
import java.security.KeyStore;

public class ClientCertificate03 {

    static public void saveKeyStore(File pkcs12File, KeyStore keyStore, char[] password) {
        try {
            keyStore.store(new FileOutputStream(pkcs12File), password);
        } catch (Exception e) {
            throw new RuntimeException("Unable to save the keystore: " + e.getMessage());
        }
    }

}
