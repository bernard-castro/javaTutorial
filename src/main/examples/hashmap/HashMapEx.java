package hashmap;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class HashMapEx {
    private static String ECX_PRIVILEGE_IS_RESELLER = "isReseller";
    private static String ECX_PRIVILEGE_IS_SUBCUSTOMER_ACCOUNT = "isSubCustomerAccount";

    public static void main(String args[]) {
        Map<String, Object> privileges = new HashMap<>();
        privileges.put(ECX_PRIVILEGE_IS_RESELLER, true);
        privileges.put(ECX_PRIVILEGE_IS_SUBCUSTOMER_ACCOUNT, true);
        log.info("privileges: {}", privileges);
        privileges.put(ECX_PRIVILEGE_IS_RESELLER, false);
        privileges.put(ECX_PRIVILEGE_IS_SUBCUSTOMER_ACCOUNT, false);
        log.info("privileges: {}", privileges);
    }
}
