package reflection;

public class IsInstance {

    public static void main(String args[])
    {
       try {
          Class cls = Class.forName("reflection.B");
          boolean b1 
            = cls.isInstance(new Integer(37));
          System.out.println(b1);
          boolean b2 = cls.isInstance(new B());
          System.out.println(b2);
       }
       catch (Throwable e) {
          System.err.println(e);
       }
    }
 }
