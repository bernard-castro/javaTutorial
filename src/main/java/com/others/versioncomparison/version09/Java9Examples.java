package com.others.versioncomparison.version09;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static org.springframework.test.util.AssertionErrors.assertTrue;

public class Java9Examples {
    // 1. Modularity
    /*
    module-info.java located on top of the code hierarchy
    module com.baeldung.java9.modules.car {
        requires com.baeldung.java9.modules.engines;
        exports com.baeldung.java9.modules.car.handling;
    }
     */

    static void main(String[] args) {
        Java9Examples java9Ex = new Java9Examples();
        java9Ex.newHttpClient();
        java9Ex.processHandle();
        java9Ex.langModify();
        java9Ex.newAPIs();
    }

    // 2. New HTTP Client
    private void newHttpClient() {
        HttpRequest request = null;
        try {
            request = HttpRequest.newBuilder()
                    .uri(new URI("https://postman-echo.com/get"))
                    .GET()
                    .build();
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

        HttpResponse<String> response = null;
        try {
            response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("newHttpClient(): response: " + response);
        System.out.println("newHttpClient(): response.body(): " + response.body());
        System.out.println("newHttpClient(): response.statusCode(): " + response.statusCode());

    }

    // 3. Process API - Process Handle
    private void processHandle() {
        ProcessHandle self = ProcessHandle.current();
        long PID = self.pid();

        // Process info
        ProcessHandle.Info procInfo = self.info();

        Optional<String[]> args = procInfo.arguments();
        Optional<String> cmd = procInfo.commandLine();
        Optional<Instant> startTime = procInfo.startInstant();
        Optional<Duration> cpuUsage = procInfo.totalCpuDuration();
        System.out.println("processHandle(): PID: " + PID);
        System.out.println("processHandle(): args: " + Arrays.toString(args.get()));
        System.out.println("processHandle(): cmd: " + cmd.get());
        System.out.println("processHandle(): startTime: " + startTime.get());
        System.out.println("processHandle(): cpuUsage: " + cpuUsage.get());

        // Process destroy
        System.out.println("childProc.count(): " + ProcessHandle.current().children().count());
        Stream<ProcessHandle> childProc = ProcessHandle.current().children();
        childProc.forEach(procHandle -> {
            System.out.println("Could not kill process " + procHandle.pid());
            assertTrue("Could not kill process " + procHandle.pid(), procHandle.destroy());
        });
    }

    // 4. Language Modifications
    private void langModify() {

        // Try-With-Resources
        /*
            In Java 7, the try-with-resources syntax requires a fresh variable to be declared for each resource being managed by the statement.

            In Java 9 there is an additional refinement: if the resource is referenced by a final or effectively final variable, a try-with-resources statement can manage a resource without a new variable being declared:

        MyAutoCloseable mac = new MyAutoCloseable();
        try (mac) {
            // do some stuff with mac
        }

        try (new MyAutoCloseable() { }.finalWrapper.finalCloseable) {
            // do some stuff with finalCloseable
        } catch (Exception ex) { }
         */

        /*
        Diamond Operator Extension
        Now we can use diamond operator in conjunction with anonymous inner classes:
         */
        FooClass<Integer> fc = new FooClass<>(1) {
            // anonymous inner class
        };

        FooClass<? extends Integer> fc0 = new FooClass<>(1) {
            // anonymous inner class
        };

        FooClass<?> fc1 = new FooClass<>(1) {
            // anonymous inner class
        };
    }

    // 5. New APIs
    private void newAPIs() {
        // Immutable set of list
        Set<String> strKeySet = Set.of("key1", "key2", "key3");
        List<String> strKeyList = List.of("key1", "key2", "key3");
        // Optional to Stream
        Optional<List<Integer>> PrimeNumbers = Optional.of(Arrays.asList(5, 7, 11, 13));
        Optional<List<Integer>> OddNumbers = Optional.of(Arrays.asList(1, 3, 5));
        Optional<List<Integer>> EvenNumbers = Optional.of(Arrays.asList(2, 4, 6, 8));
        List<Optional<List<Integer>>> listOfOptionals =
                Arrays.asList(PrimeNumbers, OddNumbers, EvenNumbers);
        System.out.println("The Structure before flattening is : " + listOfOptionals);
        List<Integer> filteredList = listOfOptionals.stream()
                .flatMap(Optional::stream)
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("The Structure after flattening is : " + filteredList);
    }

    private class FooClass<T> {
        int i;

        public FooClass() {

        }

        public FooClass(int i) {
            this.i = i;
        }
    }
}
