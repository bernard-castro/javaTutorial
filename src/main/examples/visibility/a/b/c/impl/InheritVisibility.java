package visibility.a.b.c.impl;


public class InheritVisibility extends Visibility {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		InheritVisibility p = new InheritVisibility();
		p.methodDefault();
		p.methodProtected();
		p.methodPublic();
	}

}
