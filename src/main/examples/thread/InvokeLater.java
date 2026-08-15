package thread;

import javax.swing.*;

public class InvokeLater {

    static void main(String[] args) {
        Runnable doHelloWorld = new Runnable() {
            public void run() {
                System.out.println("Hello World on " + Thread.currentThread());
            }
        };

//		 Thread t = new Thread(doHelloWorld);
//		 t.run();
        SwingUtilities.invokeLater(doHelloWorld);
        System.out.println("This might well be displayed before the other message.");
    }

}
