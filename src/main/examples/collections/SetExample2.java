package collections;

import java.util.HashSet;
import java.util.Set;

public class SetExample2 {
    public static void main(String[] args) {
        Set<Long> accessibleCustOrgs = new HashSet<>();
        accessibleCustOrgs.add(1L);
        accessibleCustOrgs.add(2L);
        accessibleCustOrgs.add(3L);
        Set<Long> custOrgIds = new HashSet<>();
        System.out.println(accessibleCustOrgs.containsAll(custOrgIds));
        custOrgIds.add(1L);
        custOrgIds.add(2L);
        System.out.println(accessibleCustOrgs.containsAll(custOrgIds));
    }
}
