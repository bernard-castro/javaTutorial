package encryption;

import java.io.*;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;


public class EncryptDecryptFileStreamWithDES {
    // 8-byte initialization vector
    private static final byte[] iv = {
            (byte) 0xB2, (byte) 0x12, (byte) 0xD5, (byte) 0xB2,
            (byte) 0x44, (byte) 0x21, (byte) 0xC3, (byte) 0xC3
    };
    private static Cipher ecipher;
    private static Cipher dcipher;

    static void main(String[] args) {
        try {
            SecretKey key = KeyGenerator.getInstance("DES").generateKey();
            AlgorithmParameterSpec paramSpec = new IvParameterSpec(iv);
            ecipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            dcipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            ecipher.init(Cipher.ENCRYPT_MODE, key, paramSpec);
            dcipher.init(Cipher.DECRYPT_MODE, key, paramSpec);
            encrypt(new FileInputStream("C:\\Java\\cleartext.txt"), new FileOutputStream("C:\\Java\\encrypted.dat"));
            decrypt(new FileInputStream("C:\\Java\\encrypted.dat"), new FileOutputStream("C:\\Java\\cleartext-reversed.txt"));
        } catch (FileNotFoundException e) {
        } catch (InvalidAlgorithmParameterException e) {
            System.out.println("Invalid Alogorithm Parameter:" + e.getMessage());
        } catch (NoSuchAlgorithmException e) {
            System.out.println("No Such Algorithm:" + e.getMessage());
        } catch (NoSuchPaddingException e) {
            System.out.println("No Such Padding:" + e.getMessage());
        } catch (InvalidKeyException e) {
            System.out.println("Invalid Key:" + e.getMessage());
        }
    }

    private static void encrypt(InputStream is, OutputStream os) {
        try {
            byte[] buf = new byte[1024];
            // bytes at this stream are first encoded
            os = new CipherOutputStream(os, ecipher);
            // read in the clear text and write to out to encrypt
            int numRead = 0;
            while ((numRead = is.read(buf)) >= 0) {
                os.write(buf, 0, numRead);
            }
            // close all streams
            os.close();
        } catch (IOException e) {
            System.out.println("I/O Error:" + e.getMessage());
        }
    }

    private static void decrypt(InputStream is, OutputStream os) {
        try {
            byte[] buf = new byte[1024];
            // bytes read from stream will be decrypted
            CipherInputStream cis = new CipherInputStream(is, dcipher);
            // read in the decrypted bytes and write the clear text to out
            int numRead = 0;
            while ((numRead = cis.read(buf)) >= 0) {
                os.write(buf, 0, numRead);
            }
            // close all streams
            cis.close();
            is.close();
            os.close();
        } catch (IOException e) {
            System.out.println("I/O Error:" + e.getMessage());
        }
    }
}
