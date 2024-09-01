package inheritance;
public class C extends B {
	public static String s = "String C"; // 3
	public int i;
	public C() { // 4
		super();
		i = 3; // 9
	}
}
