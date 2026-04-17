package com.others.tutorialspoint.java8;

public class LambdaExpressionsGreetingServiceEx {

    final static String salutation = "Hello! ";

    public static void main(String[] args) {
        GreetingService greetService1 = message ->
                System.out.println(salutation + message);
        greetService1.sayMessage("Mahesh");
    }

    interface GreetingService {
        void sayMessage(String message);
    }
}