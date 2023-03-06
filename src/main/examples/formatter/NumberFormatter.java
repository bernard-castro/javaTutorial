package formatter;

import java.text.NumberFormat;


public class NumberFormatter {

    /**
     * @param args
     */
    public static void main(String[] args) {
        // TODO Auto-generated method stub

    }

    private static String formatAmount(String amount) {
        Double amountInCents = null;
        if (isValidAmount(amount)){
            amountInCents = new Double(amount) * 100; 
        }   

        NumberFormat nf = NumberFormat.getNumberInstance();
        String amountString = nf.format(amountInCents);   
        String newamountString = null;
        String zeroString = "0";
        
        System.out.println("Amount is: " + amountString);
        if (amountString.indexOf(",") != -1){
            newamountString = amountString.replace(",", "");
        }
        if (newamountString.length() < 5){
            System.out.println("Need to pad amount");
            int diff = 5 - newamountString.length() - 1;
            for (int i=0; i<diff; ++i){
                zeroString = "0" + zeroString;
            }
        }
        System.out.println("Final amountString: " + zeroString + newamountString);
        return zeroString + newamountString;
    }

    private static boolean isValidAmount(String amount) {
        try {
            Double.parseDouble(amount);
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }

}
