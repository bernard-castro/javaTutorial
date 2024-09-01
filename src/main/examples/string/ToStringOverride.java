package string;

import java.util.ArrayList;
import java.util.List;

public class ToStringOverride {

    public String fulfillmentStatus;

    public String activationStatus;

    public String printerName;

    public List<String> supportedLetterCarrierIIDs;

    public static void main(String[] args) {
        ToStringOverride e = new ToStringOverride();
        e.fulfillmentStatus = "ORDERED";
        e.activationStatus = "ACTIVATED";
        e.printerName = "MPS";
        e.supportedLetterCarrierIIDs = new ArrayList<String>();
        e.supportedLetterCarrierIIDs.add("Hello");
        e.supportedLetterCarrierIIDs.add("There");

        System.out.println(e.toString());
    }

    /* (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
//        return ToStringBuilder.reflectionToString(this,
//                ToStringStyle.MULTI_LINE_STYLE);
//        return ToStringBuilder.reflectionToString(this,
//                ToStringStyle.DEFAULT_STYLE);
        StringBuffer buff = new StringBuffer();
        buff.append("{\n");
        buff.append("  \"fulfillmentStatus\" : \""+ fulfillmentStatus+"\",\n");
        buff.append("  \"activationStatus\" : \""+ activationStatus+"\",\n");
        buff.append("  \"printerName\" : \""+ printerName+"\",\n");
        buff.append("  \"supportedLetterCarrierIIDs\" : \""+ supportedLetterCarrierIIDs+"\"\n");
        buff.append("}");
        return buff.toString();
    }
}
