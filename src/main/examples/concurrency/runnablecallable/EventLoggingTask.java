package concurrency.runnablecallable;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class EventLoggingTask implements  Runnable{

    @Override
    public void run() {
        log.info("Message");
    }
}