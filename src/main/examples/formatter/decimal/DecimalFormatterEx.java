package formatter.decimal;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class DecimalFormatterEx {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		DecimalFormat balanceFormatter = new DecimalFormat("0.00");
		BigDecimal cardInitBalance = new BigDecimal("25");
		System.out.println(balanceFormatter.format(cardInitBalance.doubleValue()));
		cardInitBalance = new BigDecimal("25.00");
		System.out.println(balanceFormatter.format(cardInitBalance.doubleValue()));
		cardInitBalance = new BigDecimal("25.0000000000003");
		System.out.println(balanceFormatter.format(cardInitBalance.doubleValue()));
	}

}
