package com.others.versioncomparison.version11;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;


public class Java11Examples {

    // String class: isBlank, lines, strip, stripLeading, stripTrailing, and repeat.
    @Test
    public void stringTest() {
        String multilineString = "  Bernard helps \n \n developers \n explore Java.  ";
        List<String> lines = multilineString.lines()
                .filter(line -> !line.isBlank())
                .map(String::strip)
                .collect(Collectors.toList());
        assertThat(lines).containsExactly("Bernard helps", "developers", "explore Java.");
        String str = "abc";
        String repeatedStr = str.repeat(3);
        assertEquals("abcabcabc", repeatedStr);
    }

    // New File Methods
    // new readString and writeString static methods from the Files class
    @Test
    public void fileTest() {
        String tmpdir = System.getProperty("java.io.tmpdir");
        System.out.println("Temp file path: " + tmpdir);
        String fileContent = null;
        try {
            Path temp = Files.createTempFile("hello", ".file");
            System.out.println("temp : " + temp);
            Path p = Files.createTempFile("demo", ".txt");
            Path filePath = Files.writeString(p, "Sample text");
            System.out.println("filePath: " + filePath);
            fileContent = Files.readString(filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
        assertThat(fileContent).isEqualTo("Sample text");
    }

    // Collection to an Array
    @Test
    public void collectionTest() {
        List<String> sampleList = Arrays.asList("Java", "Kotlin");
        String[] sampleArray = sampleList.toArray(String[]::new);
        assertThat(sampleArray).containsExactly("Java", "Kotlin");
    }

    /*
        The Not Predicate Method
        A static not method has been added to the Predicate interface. We can use it to negate an existing predicate, much like the negate method:
     */
    @Test
    public void predicateNotTest() {
        List<String> sampleList = Arrays.asList("Java", "\n \n", "Kotlin", " ");
        List withoutBlanks = sampleList.stream()
                .filter(Predicate.not(String::isBlank))
                .collect(Collectors.toList());
        assertThat(withoutBlanks).containsExactly("Java", "Kotlin");
    }

    /*
        Local-Variable Syntax for Lambda
        Support for using the local variable syntax (var keyword) in lambda parameters was added in Java 11.
     */
    @Test
    public void localVarTest() {
        List<String> sampleList = Arrays.asList("Java", null, "Kotlin");
//        String resultString = sampleList.stream()
//                .map((@NotNull var x) -> x.toUpperCase())
//                .collect(Collectors.joining(", "));
//        assertThat(resultString).isEqualTo("JAVA, KOTLIN");
    }

    // HttpClient
    @Test
    public void httpClientTest() {
        HttpClient httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .connectTimeout(Duration.ofSeconds(20))
                .build();
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create("https://postman-echo.com/get"))
                .build();
        HttpResponse httpResponse = null;
        try {
            httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertThat(httpResponse.statusCode()).isEqualTo(200);
    }

    /*
     * Running Java Files
     *
     * OLD way
     * $ javac HelloWorld.java
     * $ java HelloWorld
     * Hello Java 8!
     *
     * NEW way
     * $ java HelloWorld.java
     * Hello Java 11!
     */

    // Dynamic Class-File Constants

    // A No-Op Garbage Collector

    /*
     * Flight Recorder
     * Java Flight Recorder (JFR)
     * -XX:StartFlightRecording=duration=120s,settings=profile,filename=java-demo-app.jfr
     */

    /*
     * Removed and Deprecated Modules
     * 1. Java EE and CORBA
     * 2. JMC and JavaFX
     * 3. Deprecated Modules
     *   Nashorn JavaScript engine, including the JJS tool
     *   Pack200 compression scheme for JAR files
     */

    /*
     * Miscellaneous ChangeJava 11 introduced a few more changes that are important to mention:

New ChaCha20 and ChaCha20-Poly1305 cipher implementations replace the insecure RC4 stream cipher
Support for cryptographic key agreement with Curve25519 and Curve448 replace the existing ECDH scheme
Upgraded Transport Layer Security (TLS) to version 1.3 brings security and performance improvements
Introduced a low latency garbage collector, ZGC, as an experimental feature with low pause times
Support for Unicode 10 brings more characters, symbols, and emojis
     */
}
