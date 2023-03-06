package cache;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {

    private final static int CACHE_MAX_SIZE = 100;
    private LinkedHashMap<String, Integer> cache;

    @SuppressWarnings("serial")
    public LinkedHashMapExample() {

        this.cache = new LinkedHashMap<String, Integer>(CACHE_MAX_SIZE, 0.75f, true) {

            protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
                // Remove the eldest entry if the size of the cache exceeds the
                // maximum size
                return size() > CACHE_MAX_SIZE;
            }
        };
    }

    public Integer getIdForName(String name) {
        Integer id = cache.get(name);

        if (id != null) {

            return id;

        } else {
            id = getIdForNameFromExternal(name);
            // TODO what to do if no id could be found for the
            // provided name in external resource?
            cache.put(name, id);
            return id;
        }
    }

    private Integer getIdForNameFromExternal(String name) {
        // TODO replace dummy-code
        return 1;
    }

}
