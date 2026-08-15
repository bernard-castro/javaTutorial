package com.bhn.security;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import craterdog.security.MessageCryptex;
import craterdog.security.RsaAesMessageCryptex;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.util.StringValueResolver;


/**
 * This class overrides the functionality of the Spring framework's PropertyPlaceHolderConfigurer
 * class to handle encrypted properties.
 *
 */
public class EncryptedPropertyConfigurer extends PropertySourcesPlaceholderConfigurer {

    static private final MessageCryptex cryptex = new RsaAesMessageCryptex();  // must be this implementation!
    static private final String ENCRYPTED_NOTATION = "{AES-128}";
    static private final String ENCODED_KEY = "YksUtRKv9Ca55kMry4tuvg==";  // base 64 encoded AES-128 key
    static protected final SecretKey key = new SecretKeySpec(Base64.decodeBase64(ENCODED_KEY),
            cryptex.getSymmetricEncryptionAlgorithm());


    /**
     * This method encrypts a property value in such a way that it can be placed in a properties
     * file and automatically decrypted using this placeholder configurer.
     *
     * @param propertyValue The property value to be encrypted.
     * @return The encrypted property value.
     */
    public String encryptPropertyValue(String propertyValue) {
        byte[] bytes = cryptex.encryptString(key, propertyValue);
        String encryptedValue = Base64.encodeBase64String(bytes);
        return ENCRYPTED_NOTATION + encryptedValue;
    }

    /*
     * This is needed because of https://jira.springsource.org/browse/SPR-8928
     */
    @Override
    protected void doProcessProperties(ConfigurableListableBeanFactory beanFactoryToProcess,
                                       final StringValueResolver valueResolver) {
        StringValueResolver valueConvertingResolver = new StringValueResolver() {
            @Override
            public String resolveStringValue(String strVal) {
                return convertPropertyValue(valueResolver.resolveStringValue(strVal));
            }
        };
        super.doProcessProperties(beanFactoryToProcess, valueConvertingResolver);
    }

    /**
     * This method decrypts a base 64 encoded, AES-128 encrypted, property value that is prefixed
     * with "{AES-128}".
     *
     * @param propertyValue The property value to be decrypted.
     * @return The decrypted property value.
     */
    @Override
    public String convertPropertyValue(String propertyValue) {
        if (StringUtils.isNotBlank(propertyValue) && propertyValue.startsWith(ENCRYPTED_NOTATION)) {
            propertyValue = propertyValue.substring(ENCRYPTED_NOTATION.length());
            byte[] bytes = Base64.decodeBase64(propertyValue);
            propertyValue = cryptex.decryptString(key, bytes);
        }
        return propertyValue;
    }

}
