package number;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;

public class NumberFormat {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		try {
			Integer.parseInt(null);
			System.out.println(true);
		} catch (NumberFormatException nfe) {
			System.out.println(false);
		}
		java.text.NumberFormat nf = java.text.NumberFormat.getInstance(); 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		df.setDecimalFormatSymbols(new DecimalFormatSymbols());

		try {
			double d = nf.parse("100.56").doubleValue();
			System.out.println(df.format(new BigDecimal(d))); //will output 123,456.78
			String s = "1,23.4.567";
			s = s.replaceAll(",", "");
			System.out.println(df.format(new BigDecimal(s))); //will output 123,456.78
		}catch (ParseException nfe) {
			System.out.println("ParseException caught");
		}catch(NumberFormatException nfe) {
			System.out.println("NumberFormatException caught");
		}
	}

}
