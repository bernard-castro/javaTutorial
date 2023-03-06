package collections;

import java.util.List;
import java.util.Map;

public class MultivaluedMapExample {

    public static void main(String[] args) {
        MultivaluedMap<String, String> metaData = new MetadataMap<String, String>();
        metaData.putSingle("$attributes", "printerName,filename");

        for (Map.Entry<String, List<String>> entry : metaData.entrySet()) {
            switch (entry.getKey()) {
                case "$first":
                    int first = Integer.parseInt(entry.getValue().get(0));
                    break;
                case "$attributes":
                	List<String> attributes = entry.getValue();
                	System.out.println(attributes);
                    break;
                case "$criteria":
                    break;
                default:
            }
        }

    }

}
