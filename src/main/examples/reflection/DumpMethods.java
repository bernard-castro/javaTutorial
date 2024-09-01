package reflection;

import java.lang.reflect.*;

public class DumpMethods {
	public static void main(String args[]) {
		try {
			Class c = Class.forName("java.lang.String");
			Method m[] = c.getDeclaredMethods();
			for (int i = 0; i < m.length; i++) {
				System.out.println(m[i].toString());
			}
		} catch (Throwable e) {
			System.err.println(e);
		}
        System.out.println();
		try {
			Class c = Class.forName("reflection.B");
			Method m[] = c.getDeclaredMethods();
			for (int i = 0; i < m.length; i++) {
				System.out.println(m[i].toString());
			}
			Method mthd = c.getMethod("method", null);
			mthd.invoke(new B(), null);
		} catch (Throwable e) {
			System.err.println(e);
		}
	}
}
