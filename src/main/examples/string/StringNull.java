package string;

public class StringNull {

	public static void main(String[] args) {
		String s = "sample";
		System.out.println("s: " + s);
        s = "sample" + null;
        System.out.println("s: " + s);
	}
}
