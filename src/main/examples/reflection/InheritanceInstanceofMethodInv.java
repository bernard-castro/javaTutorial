package reflection;

import java.lang.reflect.*;

public class InheritanceInstanceofMethodInv {

    public static void main(String args[]) {
        //Instance of
        A a = new C();
        if (a instanceof A) {
            a.method();
        } else if (a instanceof B) {
            a.method();
        } else if (a instanceof C) {
            a.method();
        }
        //Method Invocation
        try {
            A c = new C();
            Method mthd = c.getClass().getMethod("method", null);
            if (c.getClass().getName().equals("reflection.A")
                    && c.getClass().isInstance(new A())) {
                mthd.invoke(new A(), null);
            } else if (c.getClass().getName().equals("reflection.B")
                    && c.getClass().isInstance(new B())) {
                mthd.invoke(new B(), null);
            } else if (c.getClass().getName().equals("reflection.C")
                    && c.getClass().isInstance(new C())) {
                mthd.invoke(new C(), null);
            }
        } catch (Exception e) {
            System.err.println(e);
        }
        try {
            Class c = Class.forName("reflection.C");
            Method mthd = c.getMethod("method", null);
            if (c.getName().equals("reflection.A") && c.isInstance(new A())) {
                mthd.invoke(new A(), null);
            } else if (c.getName().equals("reflection.B") && c.isInstance(new B())) {
                mthd.invoke(new B(), null);
            } else if (c.getName().equals("reflection.C") && c.isInstance(new C())) {
                mthd.invoke(new C(), null);
            }
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}
