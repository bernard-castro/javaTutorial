package uuid;

import java.util.UUID;

import com.fasterxml.uuid.Generators;
import com.github.f4b6a3.uuid.UuidCreator;

/*
Summary Comparison

Approach        Best Used For           Pro                 Con
Native Java     Future-proofed modern   No external         Requires Java 26+; you must
26+             environments            dependencies        handle your own clock
                                                            monotonicity if needed
uuid-creator    Production apps on      Extremely fast,     Requires an external
                Java 8–21               great monotonicity  dependency
                                        protection
JUG             Teams already using     Trusted, well-      Requires an external
                Jackson/FasterXML       maintained          dependency
                                        ecosystem
 */
public class UUIDV7 {
    static void main() {
        // Option 1: Native Java 26+ (No Dependencies)
        // Generates a UUIDv7 based on the current system time
        UUID uuidV7Java26 = UUID.ofEpochMillis(System.currentTimeMillis());
        System.out.println("uuidV7Java26: " + uuidV7Java26);
        uuidV7Java26 = UUID.ofEpochMillis(System.currentTimeMillis());
        System.out.println("uuidV7Java26: " + uuidV7Java26);
        uuidV7Java26 = UUID.ofEpochMillis(System.currentTimeMillis());
        System.out.println("uuidV7Java26: " + uuidV7Java26);
        uuidV7Java26 = UUID.ofEpochMillis(System.currentTimeMillis());
        System.out.println("uuidV7Java26: " + uuidV7Java26);

        System.out.println("----------------------------------------");

        // Option 2: Using the uuid-creator Library (Recommended for Java 8 to 21)
        /*
           <dependency>
             <groupId>com.github.f4b6a3</groupId>
             <artifactId>uuid-creator</artifactId>
             <version>6.0.0</version> <!-- Use the latest version -->
           </dependency>
         */
        UUID uuidCreatorV7 = UuidCreator.getTimeOrderedEpoch();
        System.out.println("uuidCreatorV7: " + uuidCreatorV7);
        uuidCreatorV7 = UuidCreator.getTimeOrderedEpoch();
        System.out.println("uuidCreatorV7: " + uuidCreatorV7);
        uuidCreatorV7 = UuidCreator.getTimeOrderedEpoch();
        System.out.println("uuidCreatorV7: " + uuidCreatorV7);
        uuidCreatorV7 = UuidCreator.getTimeOrderedEpoch();
        System.out.println("uuidCreatorV7: " + uuidCreatorV7);

        System.out.println("----------------------------------------");

        // Option 3: Using the JUG Library
        /*
           <dependency>
             <groupId>com.fasterxml.uuid</groupId>
             <artifactId>java-uuid-generator</artifactId>
             <version>5.1.0</version>
           </dependency>
        */
        UUID uuidV7Generator = Generators.timeBasedEpochGenerator().generate();
        System.out.println("uuidV7Generator: " + uuidV7Generator);
        uuidV7Generator = Generators.timeBasedEpochGenerator().generate();
        System.out.println("uuidV7Generator: " + uuidV7Generator);
        uuidV7Generator = Generators.timeBasedEpochGenerator().generate();
        System.out.println("uuidV7Generator: " + uuidV7Generator);
        uuidV7Generator = Generators.timeBasedEpochGenerator().generate();
        System.out.println("uuidV7Generator: " + uuidV7Generator);
    }
}
