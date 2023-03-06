package object;

public class DisplayClassname {

	public static void main(String[] args) {
		Object o = new String();
		System.out.println(o.getClass().getName());
	}
}
