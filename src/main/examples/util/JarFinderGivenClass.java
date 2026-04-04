package util;

import org.slf4j.Logger;

import java.net.URL;
import java.security.CodeSource;
import java.security.ProtectionDomain;

public class JarFinderGivenClass {

    public static void main(String[] args) {
        Class klass = Logger.class;
        ProtectionDomain protectionDomain = klass.getProtectionDomain();
        System.out.println("protectionDomain: " + protectionDomain);
        CodeSource codeSource= protectionDomain.getCodeSource();
        System.out.println("codeSource: " + codeSource);
        URL url = codeSource.getLocation();
        System.out.println("url: " + url);

        URL location = klass.getResource('/' + klass.getName().replace('.', '/') + ".class");
        System.out.println("location: " + location);
    }
}
