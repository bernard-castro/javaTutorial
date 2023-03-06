package wrapper;

import java.math.BigDecimal;

public class BigDecimalEx {

    public static void main(String[] args) {
        BigDecimal totalLoadValue = new BigDecimal(0);
        BigDecimal denomination = new BigDecimal(25);
        BigDecimal quantity = new BigDecimal(1);
        BigDecimal product = denomination.multiply(quantity);
        System.out.println(product);
        totalLoadValue = totalLoadValue.add(product);
        System.out.println(totalLoadValue);
    }
}
