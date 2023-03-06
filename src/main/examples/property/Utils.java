package property;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Utils {

    private static String fileName = "sample.properties";
    private static Properties props;

    static {
        InputStream in = null;
        try {
            in = new FileInputStream(new File(".", fileName));
            props = new Properties();
            props.load(in);
        } catch (FileNotFoundException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return props.getProperty(key);
    }

    public static void main(String[] args) {
        String blank = Utils.getProperty("blank");
        System.out.println("\"" + blank + "\"");
    }
}
