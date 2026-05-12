package system;

import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class SystemEnv {

    /**
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("System Environment Variables:");
        Map<String, String> envMap = System.getenv();
        Set<String> unsortedSet = envMap.keySet();
        SortedSet<String> keys = new TreeSet<>(unsortedSet);
        for (String key : keys) {
            System.out.println("\nkey: " + key + " value: " + envMap.get(key));
        }
    }

}
