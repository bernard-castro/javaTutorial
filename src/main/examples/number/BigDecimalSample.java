package number;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Locale;

public class BigDecimalSample {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		BigDecimal bd = 
			 new BigDecimal("0.99999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999");
		System.out.println("         1         2         3         4         5         6         7         8         9         10        11        12        13        14        15        16        17        18        19        20        21        22        23        24        25         ");
		System.out.println("12345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890");
		System.out.println(bd.precision());
		System.out.println(bd.scale());
		System.out.println(bd);
		bd = 
			 new BigDecimal("99999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999.99999999999999999999999999999999999999999999999999999999999999999999999999");
		System.out.println("         1         2         3         4         5         6         7         8         9         10        11        12        13        14        15        16        17        18        19        20        21        22        23        24        25         ");
		System.out.println("12345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890");
		System.out.println(bd.precision());
		System.out.println(bd.scale());
		System.out.println(bd);
		bd = 
			 new BigDecimal("17954.432060156421584906638599932193756103515625");
		System.out.println("         1         2         3         4         5         6         7         8         9         10        11        12        13        14        15        16        17        18        19        20        21        22        23        24        25         ");
		System.out.println("12345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890");
		System.out.println(bd.precision());
		System.out.println(bd.scale());
		System.out.println(bd);
		if ( bd.scale() > 31 ) {
			BigDecimal bd1 = bd.setScale(31, BigDecimal.ROUND_HALF_EVEN);
			System.out.println(bd1.precision());
			System.out.println(bd1.scale());
			System.out.println(bd1);
		}
		bd = 
			 new BigDecimal("25");
		DecimalFormat df = new DecimalFormat("0.00");
		System.out.println(df.format(bd.doubleValue()));
		bd = 
			 new BigDecimal("25.0");
		System.out.println(df.format(bd.doubleValue()));
		bd = 
			 new BigDecimal("25.00");
		System.out.println(df.format(bd.doubleValue()));
		bd = 
			 new BigDecimal("25.11");
		System.out.println(df.format(bd.doubleValue()));
		bd = 
			 new BigDecimal("0");
		System.out.println(df.format(bd.doubleValue()));
	}
}
