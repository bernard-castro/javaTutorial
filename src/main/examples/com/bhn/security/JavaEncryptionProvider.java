package com.bhn.security;

import javax.crypto.SecretKey;

import craterdog.security.MessageCryptex;
import craterdog.security.RsaAesMessageCryptex;
import craterdog.utils.Base32Utils;

public class JavaEncryptionProvider

{

    private static final SecretKey key = EncryptedPropertyConfigurer.key;
    private static final MessageCryptex cryptex = new RsaAesMessageCryptex();

    public String encryptCard(String tobeEncrypted) {
        return Base32Utils.encode(cryptex.encryptString(key, tobeEncrypted));
    }

    public String decryptCard(String tobeDecrypted) {
        byte[] bytes = Base32Utils.decode(tobeDecrypted);
        return cryptex.decryptString(key, bytes);
    }

    public String encryptBank(String tobeEncrypted) {
        return Base32Utils.encode(cryptex.encryptString(key, tobeEncrypted));
    }

    public String decryptBank(String tobeDecrypted) {
        byte[] bytes = Base32Utils.decode(tobeDecrypted);
        return cryptex.decryptString(key, bytes);
    }

    public String encryptMisc(String tobeEncrypted) {
        return Base32Utils.encode(cryptex.encryptString(key, tobeEncrypted));
    }

    public String decryptMisc(String tobeDecrypted) {
        byte[] bytes = Base32Utils.decode(tobeDecrypted);
        return cryptex.decryptString(key, bytes);
    }

    public String hash(String string) {
        return cryptex.hashString(string);
    }
}
