package concurrency.runnablecallable;

import java.util.concurrent.Callable;

public class FactorialTask implements Callable<Integer> {
    int number;

    // standard constructors

    public FactorialTask(int number) {
		this.number = number;
	}

	public Integer call() throws InvalidParameterException {

        if(number < 0) {
            throw new InvalidParameterException("Number should be positive");
        }

        int fact = 1;
        // ...
        for(int count = number; count > 1; count--) {
            fact = fact * count;
        }

        return fact;
    }
}