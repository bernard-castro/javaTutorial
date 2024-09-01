package array;

import java.util.Arrays;
import java.util.List;

public class ArraysAsList2 {

    public static void main(String[] args) {
        String connectivity = "AppleWiFi,AppleWiFiSecure,NETGEAR-50,NETGEAR-HOME";
        List<String> list = Arrays.asList(connectivity.split(","));
        for(String str : list) {
            System.out.println(str);
        }
    }
}
