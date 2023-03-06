package string;

import java.util.ArrayList;
import java.util.List;

public class StringBuilderEx {

    public static void main(String[] args) {
        List<String> telemetricsIdList = new ArrayList<>();
        telemetricsIdList.add("ID1");
        telemetricsIdList.add("ID2");
        telemetricsIdList.add("ID3");
        telemetricsIdList.add("ID4");
        StringBuilder strBuilder = new StringBuilder();
        telemetricsIdList.forEach(id -> {
            strBuilder.append("'").append(id).append("'").append(",");
        });
        System.out.println("strBuilder: " + strBuilder.toString());
        if (strBuilder.toString().endsWith(",")) {
            System.out.println("ends with ,");
            strBuilder.deleteCharAt(strBuilder.lastIndexOf(","));
        }
        System.out.println("strBuilder: " + strBuilder.toString());
        System.out.println("strBuilder.length(): " + strBuilder.length());
    }

}
