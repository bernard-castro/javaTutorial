package locale;
import java.util.Locale;


public class LocaleSample {

	public static void main(String[] args) {
		Locale loc = Locale.GERMANY;
		System.out.println(loc.getLanguage());
		System.out.println(loc.getCountry());
		System.out.println(loc.toString());
		loc = new Locale("pt", "BR");
		System.out.println(loc.getLanguage());
		System.out.println(loc.getCountry());
		System.out.println(loc.toString());
	}

}
