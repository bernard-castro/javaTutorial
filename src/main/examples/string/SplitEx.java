package string;

public class SplitEx {

    public static void main(String[] args) {
        String input = " ,";
        String[] strArr = input.split(",");
        //System.out.println(strArr);
        for(String str : strArr) {
            System.out.println("str: \"" + str + "\"");
        }
        System.out.println("\n");

        input = "deviceModels.name;deviceModels.counts";
        strArr = input.split(";");
        for(String str : strArr) {
            System.out.println("str: \"" + str + "\"");
        }
        for(String str : strArr) {
            System.out.println("\n");
            String[] arr = str.split("\\.");
            for(String s : arr) {
                System.out.println("s: \"" + s + "\"");
            }
        }
    }

}
