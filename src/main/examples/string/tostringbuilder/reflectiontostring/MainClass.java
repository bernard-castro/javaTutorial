package string.tostringbuilder.reflectiontostring;

import java.util.ArrayList;
import java.util.List;


public class MainClass {
    public static void main(String[] args) {
        MyClass one = new MyClass("Becker", 35);
        MyClass two = new MyClass("Becker", 35);
        MyClass three = new MyClass("Agassi", 33);

        System.out.println("One>>>" + one);
        System.out.println("Two>>>" + two);
        System.out.println("Three>>>" + three);

        System.out.println("one equals two? " + one.equals(two));
        System.out.println("one equals three? " + one.equals(three));

        System.out.println("One HashCode>>> " + one.hashCode());
        System.out.println("Two HashCode>>> " + two.hashCode());
        System.out.println("Three HashCode>>> " + three.hashCode());

        List<MyQNA> myQNAs = new ArrayList<MyQNA>();
        MyQNA myQNA = new MyQNA();
        myQNA.setQtnId("Q1");
        myQNA.setAnswer("Q1 Answer");
        myQNAs.add(myQNA);
        myQNA = new MyQNA();
        myQNA.setQtnId("Q2");
        myQNA.setAnswer("Q2 Answer");
        myQNAs.add(myQNA);

        MyWalletPin myWalletPin = new MyWalletPin();
        myWalletPin.setWalletId(1100);
        myWalletPin.setWalletPin("1a2a");
        myWalletPin.setMyQNAs(myQNAs);

        System.out.println(myWalletPin.toString());
    }
}
