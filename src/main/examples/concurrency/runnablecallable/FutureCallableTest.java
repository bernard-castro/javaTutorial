package concurrency.runnablecallable;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import static org.junit.jupiter.api.Assertions.assertEquals;

import lombok.extern.slf4j.Slf4j;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

@Slf4j
public class FutureCallableTest {

    private ExecutorService executorService;

    @Before
    public void setup() {
        executorService = Executors.newSingleThreadExecutor();
    }

    @After
    public void cleanup() {
        executorService.shutdown();
    }

    @Test
    public void executeTaskTest() {
        Future future = executorService.submit(new EventLoggingTask());
//		try {
//			log.info("{}", future.get().toString());
//		} catch (InterruptedException | ExecutionException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
    }

    @Test
    public void whenTaskSubmitted_ThenFutureResultObtained() {
        FactorialTask task = new FactorialTask(5);
        Future<Integer> future = executorService.submit(task);

        try {
            assertEquals(120, future.get().intValue());
        } catch (InterruptedException | ExecutionException e) {
            // TODO Auto-generated catch block
            log.error("exception caught in whenTaskSubmitted_ThenFutureResultObtained: {}", e.getMessage());
        }
    }

    @Test(expected = ExecutionException.class)
    public void whenException_ThenCallableThrowsIt() {

        FactorialTask task = new FactorialTask(-5);
        Future<Integer> future = executorService.submit(task);
        try {
            Integer result = future.get().intValue();
        } catch (InterruptedException | ExecutionException e) {
            log.error("exception caught in whenException_ThenCallableThrowsIt: {}", e.getMessage());
        }
    }

    @Test
    public void whenException_ThenCallableDoesntThrowsItIfGetIsNotCalled() {
        FactorialTask task = new FactorialTask(-5);
        Future<Integer> future = executorService.submit(task);

        assertEquals(false, future.isDone());
    }


}
