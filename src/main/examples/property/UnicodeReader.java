package property;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class UnicodeReader {

	private static String unicodeCharacter;

	public static void main(String[] args) {
		FileInputStream fileInputStream = null;
		try {
				Properties property = new Properties();
				File propertiesFile = new File("./src/property/unicodeReader.properties");
				if (propertiesFile.exists() && propertiesFile.canRead()) {
					fileInputStream = new FileInputStream(propertiesFile);
					property.load(fileInputStream);
					unicodeCharacter = property.getProperty("UNICODE_CHARACTER");
				} else {
					throw new Exception(
							"Either "
									+ propertiesFile.getName()
									+ "does not exists or read permission is not allowed");
				}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (fileInputStream != null) {
				try {
					fileInputStream.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		System.out.println("unicodeCharacter: " + unicodeCharacter);
	}

}
