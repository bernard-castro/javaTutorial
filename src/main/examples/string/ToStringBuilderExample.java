package string;

import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

public class ToStringBuilderExample {

    public String fulfillmentStatus;

    public String activationStatus;

    public String printerName;

    public static void main(String[] args) {
        ToStringBuilderExample e = new ToStringBuilderExample();
        e.fulfillmentStatus = "ACTIVATED";
        e.activationStatus = "ACTIVATED";
        e.printerName = "printerName";
        e.toStringEx();
    }

    public void toStringEx() {
        System.out.println("NONE");
        System.out.println(ToStringBuilder.reflectionToString(this));
        System.out.println("DEFAULT_STYLE");
        System.out.println(ToStringBuilder.reflectionToString(this, ToStringStyle.DEFAULT_STYLE));
        System.out.println("MULTI_LINE_STYLE");
        System.out
                .println(ToStringBuilder.reflectionToString(this, ToStringStyle.MULTI_LINE_STYLE));
        System.out.println("NO_FIELD_NAMES_STYLE");
        System.out.println(ToStringBuilder.reflectionToString(this,
                ToStringStyle.NO_FIELD_NAMES_STYLE));
        System.out.println("SHORT_PREFIX_STYLE");
        System.out.println(ToStringBuilder.reflectionToString(this,
                ToStringStyle.SHORT_PREFIX_STYLE));
        System.out.println("SIMPLE_STYLE");
        System.out.println(ToStringBuilder.reflectionToString(this, ToStringStyle.SIMPLE_STYLE));
    }
}
