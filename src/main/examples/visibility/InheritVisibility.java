package visibility;

import visibility.a.b.c.impl.Visibility;


public class InheritVisibility extends Visibility{

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		InheritVisibility p = new InheritVisibility();
		p.methodPublic();
		p.methodProtected();
	}

}
