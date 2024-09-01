package threadsafe;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicReference;


public class AtomicReferenceExample {

    public static void main(String args[]) {
        BigDecimal orig = new BigDecimal("0");
        BigDecimal incrementBy = new BigDecimal("100");
        AtomicReference<BigDecimal> reference = new AtomicReference<>(orig);


        AtomicReferenceExample are = new AtomicReferenceExample();
        are.updateBigDecimal(reference, incrementBy);

        System.out.println(reference.get().toString());
    }

    private void updateBigDecimal(AtomicReference<BigDecimal> reference, BigDecimal incrementBy){
        while(true){
            BigDecimal oldValue = reference.get();
            if(reference.compareAndSet(oldValue, oldValue.add(incrementBy))){
                return;
            }
        }
    }
}
