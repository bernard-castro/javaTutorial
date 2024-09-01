package com.java.calculator.codebyte;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Using the Java language, have the function Calculator(str) take the str parameter being passed and evaluate the
 * mathematical expression within in. For example, if str were "2+(3-1)*3" the output should be 8.
 * Another example: if str were "(2-0)(6/2)" the output should be 6. There can be parenthesis within the string so you
 * must evaluate it properly according to the rules of arithmetic.
 * The string will contain the operators: +, -, /, *, (, and ). If you have a string like this: #/#*# or #+#(#)/#,
 * then evaluate from left to right. So divide then multiply, and for the second one multiply, divide, then add.
 * The evaluations will be such that there will not be any decimal operations, so you do not need to account for
 * rounding and whatnot.
 *
 * @author Aji Subastian
 */
public class Calculator {

    public static void main(String[] args) {
        // keep this function call here
        Scanner  s = new Scanner(System.in);
        System.out.print(calculate(s.nextLine()));
    }

    static String calculate(String str) {
        str = str.replaceAll("\\s", "");
        str = str.replaceAll("[)][(]", ")*(");
        str = str.replaceAll("([0-9])[(]", "$1*(");
        str = str.replaceAll("[)]([0-9])", ")*$1");

        List<String> operations = parseOperations(str);
        operations = evalBraces(operations);
        operations = evalMultiplyDivide(operations);
        operations = evalAddSubstract(operations);

        return String.valueOf(operations.get(0));
    }

    static boolean hasNext(int i, String[] spl) {
        return (i + 1) < spl.length;
    }

    static int indexOfOperator(int x, int i, String[] spl) {
        return  (i == 0) ? x : ((hasNext(i, spl)) ? (x + 1) : -1);
    }

    static String operatorSymbol(int i, String[] spl, String str, int x) {
        return (hasNext(i, spl)) ? String.valueOf(str.charAt(x)) : "";
    }

    static List<String> parseOperations(String str) {
        List<String> operations = new ArrayList<>();
        String[] spl = str.split("[*/+-]");
        int operatorIndex = 0;
        for (int i = 0; i < spl.length; i++) {
            String s = spl[i];
            operatorIndex = operatorIndex + spl[i].length();
            operatorIndex = indexOfOperator(operatorIndex, i, spl);
            String operator = operatorSymbol(i, spl, str, operatorIndex);

            if (s.charAt(0) == '(') {
                s += operator;
                operations.add(s);
            } else if (s.charAt(s.length() - 1) == ')') {
                s = operations.get(operations.size() - 1) + s;
                operations.set(operations.size() - 1, s);
                if (hasNext(i, spl)) {
                    operations.add(operator);
                }
            } else {
                operations.add(s);
                if (hasNext(i, spl)) {
                    operations.add(operator);
                }
            }
        }

        return operations;
    }

    static List<String> evalBraces(List<String> src) {
        List<String> tmpList = new ArrayList<>(src);
        for (int i = 0; i < src.size(); i++) {
            String v = src.get(i);
            if (v.charAt(0) == '(') {
                String s = v.substring(1, v.length() - 1);
                List<String> tmps = parseOperations(s);
                tmps = evalMultiplyDivide(tmps);
                tmps = evalAddSubstract(tmps);
                tmpList.set(i, tmps.get(0));
            }
        }
        return tmpList;
    }

    static List<String> evalMultiplyDivide(List<String> src) {
        List<String> tmpList = new ArrayList<>(src);
        for (int i = 0; i < src.size(); i++) {
            String v = src.get(i);
            if (v.matches("[*/]")) {
                int prevIndex = i - 1;
                int nextIndex = i + 1;
                int n1 = Integer.parseInt(src.get(prevIndex));
                int n2 = Integer.parseInt(src.get(nextIndex));
                int nx = (v.equals("*")) ? (n1 * n2) : (n1 / n2);
                tmpList.set(i, String.valueOf(nx));
                tmpList.remove(nextIndex);
                tmpList.remove(prevIndex);

                return evalMultiplyDivide(tmpList);
            }
        }

        return tmpList;
    }

    static List<String> evalAddSubstract(List<String> src) {
        List<String> tmpList = new ArrayList<>(src);
        for (int i = 0; i < src.size(); i++) {
            String v = src.get(i);
            if (v.equals("+") || v.equals("-")) {
                int prevIndex = i - 1;
                int nextIndex = i + 1;
                int n1 = Integer.parseInt(src.get(prevIndex));
                int n2 = Integer.parseInt(src.get(nextIndex));
                int nx = (v.equals("+")) ? (n1 + n2) : (n1 - n2);
                tmpList.set(i, String.valueOf(nx));
                tmpList.remove(nextIndex);
                tmpList.remove(prevIndex);

                return evalAddSubstract(tmpList);
            }
        }

        return tmpList;
    }
}