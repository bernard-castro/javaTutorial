package currency;

import java.util.Currency;
import java.util.Locale;

public class CurrencyTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Currency.getInstance("USD");
		Currency.getInstance("MXN");
        Currency currency = Currency.getInstance(Locale.US);
		System.out.println(currency.getCurrencyCode());
        System.out.println(currency.getSymbol());
	}

}
