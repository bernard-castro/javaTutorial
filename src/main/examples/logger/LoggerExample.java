package logger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggerExample {

	private static Logger logger = LoggerFactory.getLogger(LoggerExample.class);

	public static void main(String[] args) {
		logger.error("{}, {}! An exception occurred!", 
				  "Hello", 
				  "World", 
				  new Exception("Custom exception"));
		logger.error("{}, {}! An exception occurred!", 
				  new Exception("Custom exception"));
	}

}
