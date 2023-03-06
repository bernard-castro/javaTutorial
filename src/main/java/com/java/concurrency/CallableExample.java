package com.java.concurrency;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExample implements Callable<Integer> {
    int number;

    public CallableExample(int number) {
        this.number = number;
    }

    @Override
    public Integer call() throws InvalidParamaterException {
        int fact=1;
        if(number < 0)
            throw new InvalidParamaterException("Number must be positive");

        for(int count=number;count>1;count--){
            fact=fact * count;
        }

        return fact;
    }

    private class InvalidParamaterException extends Exception {
        public InvalidParamaterException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {
    	ExecutorService service =  Executors.newSingleThreadExecutor();
    	CallableExample task = new CallableExample(5);
        Future<Integer> future = service.submit(task);
        try {
			System.out.println(future.get().toString());
		} catch (InterruptedException | ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    
	}
}

/*
public interface Callable<V> {
    V call() throws Exception;
}
*/
