package com.others.calculator;

import java.util.Scanner;

public class BaeldungSimpleCalculator {

    public static void main(String[] args) {
        System.out.println("---------------------------------- \n" +
                "Welcome to Basic Calculator \n" +
                "----------------------------------");
        System.out.println("Following operations are supported : \n" +
                "1. Addition (+) \n" +
                "2. Subtraction (-) \n" +
                "3. Multiplication (*) \n" +
                "4. Division (/) \n");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        double num1 = scanner.nextDouble();

        System.out.println("Enter an operator: (+ OR - OR * OR /) ");
        char operation = scanner.next().charAt(0);

        System.out.println("Enter the second number: ");
        double num2 = scanner.nextDouble();

        if (!(operation == '+' || operation == '-' || operation == '*' || operation == '/')) {
            System.err.println("Invalid Operator. Please use only + or - or * or /");
        }
        if (operation == '/' && num2 == 0.0) {
            System.err.println("The second number cannot be zero for division operation.");
        }

        System.out.print(num1 + " " + operation + " " + num2 + " = ");
        switch (operation) {
            case '+':
                System.out.println(num1 + num2);
                break;
            case '-':
                System.out.println(num1 - num2);
                break;
            case '*':
                System.out.println(num1 * num2);
                break;
            case '/':
                System.out.println(num1 / num2);
                break;
            default:
                System.err.println("Invalid Operator Specified.");
                break;
        }
    }

}
