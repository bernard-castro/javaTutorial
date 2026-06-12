package string;

import org.apache.commons.lang3.StringUtils;


public class IndexOfEx {

    public static void main(String[] args) {
        
        String dropshipOrderId = "{\"orderId\":\"A9CSD6KG2RRZBNDVV4H8KLS5N4\"}";
        //String dropshipOrderId = "A9CSD6KG2RRZBNDVV4H8KLS5N4";
        System.out.println("dropshipOrderId: " + dropshipOrderId);

        if (StringUtils.isNotBlank(dropshipOrderId) && !dropshipOrderId.startsWith("{") && (dropshipOrderId.indexOf(":") < 0) && (dropshipOrderId.indexOf("orderId") < 0)) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }

        System.out.println("StringUtils.isNotBlank(dropshipOrderId): " + StringUtils.isNotBlank(dropshipOrderId));
        System.out.println("dropshipOrderId.startsWith(\"{\"): " + (dropshipOrderId.startsWith("{")));
        System.out.println("dropshipOrderId.indexOf(\":\"): " + dropshipOrderId.indexOf(":"));
        System.out.println("dropshipOrderId.indexOf(\"orderId\"): " + dropshipOrderId.indexOf("orderId"));

        System.out.println("");
        System.out.println("");
        System.out.println("");
        String originalPath = "filenameTest.xml";
        String fileName = null;
        if (StringUtils.isNotBlank(originalPath)) {
            int idx = originalPath.lastIndexOf("/");
            fileName = originalPath
                    .substring(idx + 1);
        }
        System.out.println("fileName: " + fileName);
        

    }

}
