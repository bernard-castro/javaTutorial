package exception;


public class GetSimpleName {

    public static void main(String[] args) {
        RuntimeException e = new RuntimeException("error message");
        System.out.println(e.getClass().getName());
        System.out.println(e.getClass().getSimpleName());
    }
}
