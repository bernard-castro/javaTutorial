package visibility.a.b.c.impl;


public class AccessVisibility {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Visibility p = new Visibility();
		p.methodDefault();
		p.methodProtected();
		p.methodPublic();
	}

}
