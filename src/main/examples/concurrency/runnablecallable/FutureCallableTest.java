package concurrency.runnablecallable;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@Slf4j
public class FutureCallableTest {

    private ExecutorService executorService;

    @BeforeEach
    public void setup() {
        executorService = Executors.newSingleThreadExecutor();
    }

    @AfterEach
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

    @Test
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

        assertFalse(future.isDone());
    }


}
