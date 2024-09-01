package concurrency.asynchronous;

public class Async1Thread {
    public static void main(String[] args) {
        int number = 4;
        Thread newThread = new Thread(() -> {
            System.out.println("Factorial of " + number + " is: " + factorial(number));
        });
        newThread.start();
    }

    public static long factorial(int n) {
        if (n <= 2) {
            return n;
        }
        return n * factorial(n - 1);
    }
}
