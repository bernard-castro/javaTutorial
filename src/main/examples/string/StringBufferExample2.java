package string;

public class StringBufferExample2 {

    public static void main(String[] args) {
        String str = "The Sky is blue";
        String[] splitArr = str.split(" ");
        String output = "";
        for (int i = splitArr.length -1; i >=0;i--) {
            output += splitArr[i] + " ";
        }
        output.trim();
        System.out.print(output);
    }

}
