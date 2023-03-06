package currency;

import java.util.Currency;
import java.util.Locale;

public class CurrencyExample {
	public static void main(String[] args) {
		Currency currency = Currency.getInstance(Locale.JAPAN);
		System.out.println("\nCurrency.getSymbol() = " + currency.getSymbol());
		System.out.println("Currency.getCurrencyCode() = " + currency.getCurrencyCode());
		currency = Currency.getInstance(Locale.UK);
		System.out.println("\nCurrency.getSymbol() = " + currency.getSymbol());
		System.out.println("Currency.getCurrencyCode() = " + currency.getCurrencyCode());
		currency = Currency.getInstance(new Locale("in", "ID"));
		System.out.println("\nCurrency.getSymbol() = " + currency.getSymbol());
		System.out.println("Currency.getCurrencyCode() = " + currency.getCurrencyCode());
		currency = Currency.getInstance(Locale.CANADA);
		System.out.println("\nCurrency.getSymbol() = " + currency.getSymbol());
		System.out.println("Currency.getCurrencyCode() = " + currency.getCurrencyCode());
		currency = Currency.getInstance(Locale.CANADA_FRENCH);
		System.out.println("\nCurrency.getSymbol() = " + currency.getSymbol());
		System.out.println("Currency.getCurrencyCode() = " + currency.getCurrencyCode());
		currency = Currency.getInstance(Locale.US);
		System.out.println("\nCurrency.getSymbol() = " + currency.getSymbol());
		System.out.println("Currency.getCurrencyCode() = " + currency.getCurrencyCode());
		System.out.println("Currency.getDefaultFractionDigits() = " + currency.getDefaultFractionDigits());
		System.out.println("Currency.getSymbol() = " + currency.getSymbol());
	}
}
