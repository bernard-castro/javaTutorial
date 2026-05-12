package system;

import java.util.Properties;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class SystemProperties {

    /**
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("System Properties:");
        Properties properties = System.getProperties();
        Set<Object> unsortedSet = properties.keySet();
        SortedSet<Object> sortedSet = new TreeSet<>(unsortedSet);
        for (Object o : sortedSet) {
            String key = String.valueOf(o);
            System.out.println("\nkey: " + key + " value: " + System.getProperty(key));
        }
    }

}
