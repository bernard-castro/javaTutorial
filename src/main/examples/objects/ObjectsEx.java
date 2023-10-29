package objects;

import org.springframework.util.*;

import java.util.*;

public class ObjectsEx {

    public static void main(String[] args) {
        int loops = 10500;
        long time = performObjectsNonNull(loops, new Object());
        System.out.printf("Objects.nonNull() took %s milliseconds with %s loops and non null obj.\n", time, loops);
        time = performObjectsNonNull(loops, null);
        System.out.printf("Objects.nonNull() took %s milliseconds with %s loops and null obj.\n", time, loops);
        performObjectNotEqualToNull(loops, new Object());
        System.out.printf("obj != null took %s milliseconds with %s loops and non null obj.\n", time, loops);
        performObjectNotEqualToNull(loops, null);
        System.out.printf("obj != null took %s milliseconds with %s loops and null obj.\n", time, loops);
    }

    private static long performObjectsNonNull(int loops, Object obj) {
        StopWatch sw = new StopWatch();
        sw.start();
        for (int i = 0; i < loops ; i++) {
            if (Objects.nonNull(obj)) {
                // do nothing
            }
        }
        sw.stop();
        return sw.getTotalTimeMillis();
    }

    private static long performObjectNotEqualToNull(int loops, Object obj) {
        StopWatch sw = new StopWatch();
        sw.start();
        for (int i = 0; i < loops ; i++) {
            if (obj != null) {
                // do nothing
            }
        }
        sw.stop();
        return sw.getTotalTimeMillis();
    }

}
