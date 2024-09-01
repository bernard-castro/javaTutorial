package generics;

import java.util.ArrayList;
import java.util.List;

public class ExtendsSuper {

	public static void main(String args[]) {
        List<? extends A> list1 = new ArrayList<A>();
        List<? extends B> list2 = new ArrayList<B>();
        List<? extends C> list3 = new ArrayList<C>();

        List<? super A> list4 = new ArrayList<A>();
        List<? super B> list5 = new ArrayList<B>();
        List<? super C> list6 = new ArrayList<C>();

        A a = new A();
        B b = new B();
        C c = new C();

//        list1.add(a);
//        list1.add(b);
//        list1.add(c);
//
//        list2.add(a);
//        list2.add(b);
//        list2.add(c);
//
//        list3.add(a);
//        list3.add(b);
//        list3.add(c);

        list4.add(a);
        list4.add(b);
        list4.add(c);

//        list5.add(a);
//        list5.add(b);
//        list5.add(c);
//
//        list6.add(a);
//        list6.add(b);
//        list6.add(c);

	}
}
