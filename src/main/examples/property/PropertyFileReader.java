package property;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileReader {

	public static void main(String args[]) throws FileNotFoundException,
			IOException {

		// Reading properties file in Java example
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("C:/development/Examples/src/property/sample.properties");

		// loading properites from properties file
		props.load(fis);

		// reading proeprty
		String value = props.getProperty("with space");
		System.out.println("with space: " + value);
		value = props.getProperty("Cabela's");
		System.out.println("Cabela's: " + value);
		value = props.getProperty("Recreational Equipment, Inc.");
		System.out.println("Recreational Equipment, Inc.: " + value);
		value = props.getProperty("Mimi's Café");
		System.out.println("Mimi's Café: " + value);
	}
}
