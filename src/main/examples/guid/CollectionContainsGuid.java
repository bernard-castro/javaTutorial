package guid;

import java.util.HashSet;
import java.util.Set;

import com.bhn.general.util.Guid;

public class CollectionContainsGuid {

    /**
     * @param args
     */
    public static void main(String[] args) {
        Set<Guid> existingProdIds = new HashSet<Guid>();
        existingProdIds.add(new Guid("KGPR4AZ3TSV3ZWG479NQN37B7C"));
        existingProdIds.add(new Guid("22GYN3YNF6F1QYZ7DAR3ALZP60"));
        existingProdIds.add(new Guid("N8J37RVD9W8Z7C1JZ94AZDPJB4"));
        existingProdIds.add(new Guid("MXY7XRTSX79VWC3XLSC7N19YY8"));
        existingProdIds.add(new Guid("LJH41QA1C863JTAPJ298VB9N98"));
        existingProdIds.add(new Guid("YN34J70RZNZBVY492ZB3BLC7N4"));
        existingProdIds.add(new Guid("YG7XSCDT31V97LATPL12QLYPB0"));
        existingProdIds.add(new Guid("P8WMKH01T3T16VC2PSLY3BYRWM"));
        existingProdIds.add(new Guid("YC0T09WZ9BNP1F5SB978ZPZPSH"));
        Set<Guid> omsProdIds = new HashSet<Guid>();
        omsProdIds.add(new Guid("YC0T09WZ9BNP1F5SB978ZPZPSH"));
        omsProdIds.add(new Guid("22GYN3YNF6F1QYZ7DAR3ALZP60"));
        omsProdIds.add(new Guid("KGPR4AZ3TSV3ZWG479NQN37B7C"));
        omsProdIds.add(new Guid("MXY7XRTSX79VWC3XLSC7N19YY8"));
        omsProdIds.add(new Guid("N8J37RVD9W8Z7C1JZ94AZDPJB4"));
        omsProdIds.add(new Guid("LJH41QA1C863JTAPJ298VB9N98"));
        omsProdIds.add(new Guid("YG7XSCDT31V97LATPL12QLYPB0"));
        omsProdIds.add(new Guid("YN34J70RZNZBVY492ZB3BLC7N4"));
        omsProdIds.add(new Guid("P8WMKH01T3T16VC2PSLY3BYRWM"));

        boolean isIdentical = true;
        // compare contents
        for (Guid existingProdGuid : existingProdIds) {
            if (!omsProdIds.contains(existingProdGuid)) {
                isIdentical = false;
                break;
            }
        }
        System.out.println("isIdentical: " + isIdentical);
    }

}
