package number;

import java.math.BigDecimal;

public class BigDecimalExample {

	public static void main(String args[]) {
		Double d = new Double("33.44");
		System.out.println("d: " + d);
		BigDecimal bg = new BigDecimal(d);
		System.out.println("bg: " + bg);
		bg = new BigDecimal(d.toString());
		System.out.println("bg: " + bg);
		bg = new BigDecimal("a.00");
	}
}
