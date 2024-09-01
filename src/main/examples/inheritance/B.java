package inheritance;
public class B extends A {
	public static String s = "String B"; // 2
	public int i;
	public B() { // 5
		super();
		i = 2; // 8
	}
}
