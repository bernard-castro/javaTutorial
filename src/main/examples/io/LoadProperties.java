package io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class LoadProperties {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		new LoadProperties().init();
	}

	public void init() {
		long sleepTime = 0;
		FileInputStream fileInputStream = null;
		String propFileName = "loadProperties.properties";
		try {
			Properties property = new Properties();
			File propertiesFile = new File("./src/" + propFileName);
			if (propertiesFile.exists() && propertiesFile.canRead()) {
				fileInputStream = new FileInputStream(propertiesFile);
				property.load(fileInputStream);
				sleepTime = Long.parseLong(property.getProperty("SLEEP_TIME"));
				System.out.println("FileInputStream: sleepTime: " + sleepTime);
			} else {
				throw new FileNotFoundException("Either " + propertiesFile.getName()
						+ "does not exists or read permission is not allowed");
			}
			//InputStream inputStream = this.getClass().getClassLoader()
			InputStream inputStream = LoadProperties.class.getClassLoader()
					.getResourceAsStream(propFileName);
			if (inputStream != null) {
				property.load(inputStream);
				sleepTime = Long.parseLong(property.getProperty("SLEEP_TIME"));
				System.out.println("InputStream: sleepTime: " + sleepTime);
			} else {
				throw new FileNotFoundException("property file '"
						+ propFileName + "' not found in the classpath");
			}
		} catch (Exception e) {
			System.err.println("Unable to load properties: " + e.getMessage());
		} finally {
			if (fileInputStream != null) {
				try {
					fileInputStream.close();
				} catch (IOException e) {
					System.err.println("Error in Closing FileInputStream: "
							+ e.getMessage());
				}
			}
		}
	}
}
