package com.others.calculator.codebyte;

import java.util.ArrayList;
import java.util.List;

public class MyCoderByteCalculator {

    public static String Calculator(String str) {
        System.out.println("str: " + str);
        List<String> list = new ArrayList<>();

        for (int i = 0; i < str.length(); i++) {
            String iStr = String.valueOf(str.charAt(i));
            if ("(".equals(iStr)) {
                int firstIndex = str.indexOf(")", i);
                String exp = str.substring(i, firstIndex + 1);
                list.add(evaluate(String.valueOf(exp.charAt(1)), String.valueOf(exp.charAt(2)), String.valueOf(exp.charAt(3))));
                i = firstIndex;
            } else {
                list.add(iStr);
            }
        }
        System.out.println("list1: " + list);

        perform(list, "*", "/");
        perform(list, "+", "-");
        System.out.println("list2: " + list);

//        return newList.toString();
        return list.get(0);
    }

    private static void perform(List<String> list, String op1, String op2) {
        while (list.indexOf(op1) > 0 || list.indexOf(op2) > 0) {
            int idx = 0;
            if (list.indexOf(op1) > 0 && list.indexOf(op2) > 0) {
                if (list.indexOf(op1) < list.indexOf(op2)) {
                    idx = list.indexOf(op1);
                } else {
                    idx = list.indexOf(op2);
                }
            } else if (list.indexOf(op1) > 0) {
                idx = list.indexOf(op1);
            } else if (list.indexOf(op2) > 0) {
                idx = list.indexOf(op2);
            }

            if (idx > 0) {
                list.add(idx - 1, evaluate(list.get(idx - 1), list.get(idx), list.get(idx + 1)));
                list.remove(idx);
                list.remove(idx);
                list.remove(idx);
            }
        }
    }

    private static String evaluate(String operand1, String operator, String operand2) {
        int result = 0;
        switch (operator) {
            case "+":
                result = Integer.parseInt(operand1) + Integer.parseInt(operand2);
                break;
            case "-":
                result = Integer.parseInt(operand1) - Integer.parseInt(operand2);
                break;
            case "*":
                result = Integer.parseInt(operand1) * Integer.parseInt(operand2);
                break;
            case "/":
                result = Integer.parseInt(operand1) / Integer.parseInt(operand2);
                break;
            default:
        }
        return String.valueOf(result);
    }

    public static void main(String[] args) {
        String s = "(9+1)/2*5";
//        String s = "6+(4*5)/5-2";
        System.out.print("Result is: " + Calculator(s));
        // keep this function call here
//    Scanner s = new Scanner(System.in);
//    System.out.print(Calculator(s.nextLine()));
    }

}