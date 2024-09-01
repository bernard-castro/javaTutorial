package inheritance;
public class ABCApp {
	public static void main(String[] args) {

		/*
		 *  instanceof and Class.getName()
		 *  are equal
		 */
		A a1 = new C();
		if (a1 instanceof C) {
			System.out.println("a1 instanceof C");
		} else {
			System.out.println("a1 NOT instanceof C");
		}
		if (a1.getClass().getName().equals("C")) {
			System.out.println("a1 is C");
		} else {
			System.out.println("a1 is NOT C");
		}

		A a2 = new B();
		if (a2 instanceof B) {
			System.out.println("a2 instanceof B");
		} else {
			System.out.println("a2 NOT instanceof B");
		}
		if (a2.getClass().getName().equals("B")) {
			System.out.println("a2 is B");
		} else {
			System.out.println("a2 is NOT B");
		}
	}
}
