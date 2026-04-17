package com.others.calculator;

import java.util.List;
import java.util.Scanner;

/**
 * @author bernard.castro
 */
public class MyCalculatorImpl {

    private double firstOperand;
    private double secondOperand;
    private double result;
    private String operator;
    List<String> operators;

    public MyCalculatorImpl() {
        operator = "";
        operators = List.of("+", "-", "*", "/", "=");
    }

    public static void main(String[] args) {

        var myCalculator = new MyCalculatorImpl();
        myCalculator.printInstructions();
        myCalculator.processCalculator();

        System.out.println("Goodbye!");
    }

    private void printInstructions() {
        System.out.println("----------------------------------------------------------------------------------------\n" +
                "|   Welcome to Bernard's Calculator Implementation                                     |\n" +
                "|     Behaves exactly like of macOS calculator without UI                              |\n" +
                "----------------------------------------------------------------------------------------");
        System.out.println("| Enter any of the following and press <ENTER> key:                                    |\n" +
                "|   0 to " + Double.MAX_VALUE + " (operand),                                             |\n" +
                "|   / (divide), X or x (multiply), - (minus), + (plus), = (equals),                    |\n" +
                "|   C or c (clear previous input), AC or ac (clear all),                               |\n" +
                "|   '+/-' (negate), % (convert to percent)                                             |\n" +
                "----------------------------------------------------------------------------------------\n" +
                "| Example 1: 10 <enter>, + <enter>, 20 <enter>, - <enter>, 25 <enter>, = <enter>       |\n" +
                "| Example 2: 10 <enter>, + <enter>, 20 <enter>, '+/-' <enter>, = <enter>               |\n" +
                "| Example 3: 10 <enter>, + <enter>, 20 <enter>, '%' <enter>, = <enter>                 |\n" +
                "| Example 4: 10 <enter>, 'C' <enter>, 25 <enter>, '+' <enter>, 25 <enter>, = <enter>   |\n" +
                "----------------------------------------------------------------------------------------\n" +
                "| Q or q (quit or exit)                                                                |\n" +
                "----------------------------------------------------------------------------------------");
    }

    private void processCalculator() {
        var previousInput = "";
        var scanner = new Scanner(System.in);
        var currentInput = scanner.next().toUpperCase();

        while (!"Q".equals(currentInput)) {
            if (isInputNumeric(currentInput)) {
                processNumericInput(currentInput);
            } else {
                processOperatorInput(currentInput, previousInput);
            }
            if (!"C".equals(currentInput)) {
                previousInput = currentInput;
            }
            currentInput = scanner.next().toUpperCase();
        }

    }

    private boolean isInputNumeric(String currentInput) {
        if (null == currentInput) return false;
        try {
            Double.parseDouble(currentInput);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void processNumericInput(String currentInput) {
        var inDouble = Double.parseDouble(currentInput);
        if (firstOperand == 0.0 && secondOperand == 0.0 && operator.isBlank()) {
            firstOperand = inDouble;
        } else if (firstOperand != 0.0 && secondOperand == 0.0 && !operator.isBlank()) {
            secondOperand = inDouble;
        } else {
            System.err.println("The current input will not be considered. Please enter an operator instead or Q to quit.");
        }
    }

    private void processOperatorInput(String currentInput, String previousInput) {
        switch (currentInput) {
            case "=":
                performEquals();
                break;
            case "-":
            case "+":
            case "*":
            case "/":
                handleArithmeticOperator(currentInput);
                break;
            case "+/-":
                performNegation();
                break;
            case "%":
                performPercentage(previousInput);
                break;
            case "C":
                performClear(previousInput);
                break;
            case "AC":
                performAllClear();
                break;
            default:
                System.err.println("The current input not valid. Please refer to instructions");
        }
    }

    private void performEquals() {
        if (firstOperand != 0.0 && secondOperand != 0.0 && !operator.isBlank()) {
            result = compute(firstOperand, secondOperand, operator);
            firstOperand = result;
            secondOperand = 0.0;
            operator = "";
            System.out.println("Result is: " + result);
        } else if (firstOperand == result) {
            System.out.println("Result is: " + result);
        } else {
            System.err.println("Wrong current input value. Please see instructions or enter Q to quit.");
        }
    }

    private double compute(double prevDouble, double nextDouble, String prevOp) {
        switch (prevOp) {
            case "+":
                return prevDouble + nextDouble;
            case "-":
                return prevDouble - nextDouble;
            case "*":
                return prevDouble * nextDouble;
            case "/":
                return prevDouble / nextDouble;
            default:
                return 0.0;
        }
    }

    private void handleArithmeticOperator(String currentInput) {
        if (firstOperand != 0.0 && secondOperand == 0.0 && operator.isBlank()) {
            operator = currentInput;
        } else if (firstOperand != 0.0 && secondOperand != 0.0 && !operator.isBlank()) {
            result = compute(firstOperand, secondOperand, operator);
            firstOperand = result;
            operator = currentInput;
            secondOperand = 0.0;
            System.out.println("Result is: " + result);
        }
    }

    private void performNegation() {
        if (firstOperand != 0.0 && secondOperand == 0.0 && operator.isBlank()) {
            firstOperand = -firstOperand;
            result = -result;
            System.out.println("Equivalent negated value is: " + firstOperand);
        } else if (firstOperand != 0.0 && secondOperand != 0.0 && !operator.isBlank()) {
            secondOperand = -secondOperand;
            System.out.println("Equivalent negated value is: " + secondOperand);
        }
    }

    private void performPercentage(String previousInput) {
        if (firstOperand != 0.0 && secondOperand == 0.0 && operator.isBlank() && operators.contains(previousInput)) {
            firstOperand = firstOperand / 100;
            result = result / 100;
            System.out.println("Equivalent percent value is: " + firstOperand);
        } else if (firstOperand != 0.0 && secondOperand != 0.0 && !operator.isBlank()) {
            secondOperand = secondOperand / 100;
            System.out.println("Equivalent percent value is: " + secondOperand);
        }
    }

    private void performClear(String previousInput) {
        if (isInputNumeric(previousInput)) {
            double prevInDouble = Double.parseDouble(previousInput);
            if (0.0 != firstOperand && 0.0 != secondOperand && secondOperand == prevInDouble) {
                secondOperand = 0.0;
            } else if (0.0 != firstOperand && 0.0 == secondOperand && firstOperand == prevInDouble) {
                firstOperand = 0.0;
                result = 0.0;
            } else {
                System.err.println("Error in clear operation.");
            }
        } else {
            if (operator.equals(previousInput) && 0.0 == secondOperand) {
                operator = "";
            }
        }
        System.out.println("The current input is cleared.");
    }

    private void performAllClear() {
        firstOperand = 0.0;
        operator = "";
        secondOperand = 0.0;
        result = 0.0;
        System.out.println("All cleared.");
    }

}

