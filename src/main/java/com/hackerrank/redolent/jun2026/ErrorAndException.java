package com.hackerrank.redolent.jun2026;

public class ErrorAndException {
    static void main() {
        //public class Error extends Throwable
        Error e = new Error("message");
        //public class Exception extends Throwable
        Exception ex = new Exception("message");
        //public class RuntimeException extends Exception
        RuntimeException re = new RuntimeException("message");

        System.out.println("Hello, World!");
    }
}
