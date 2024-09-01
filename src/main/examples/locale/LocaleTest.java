package locale;
import java.util.Locale;


public class LocaleTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		System.out.println("Country: " + Locale.getDefault().getCountry());
		System.out.println("Language: " + Locale.getDefault().getLanguage());
        System.out.println("Country: " + Locale.US.getCountry());
        System.out.println("Language: " + Locale.US.getLanguage());
        System.out.println("Locale: " + Locale.US.toString());
	}

}
