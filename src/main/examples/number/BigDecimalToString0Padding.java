package number;

import java.math.BigDecimal;

import org.apache.commons.lang.StringUtils;

public class BigDecimalToString0Padding {
	public static void main(String[] args) {
		BigDecimal bd = new BigDecimal("33.44");
		System.out.println(StringUtils.leftPad(bd.toString().replace(".", ""), 12, "0"));
	}
}
