package visa;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.commons.lang.StringUtils;

public class VcmDuplicateBag2 {

    public static void main(String[] args) {
        method2();
    }

    private static void method2() {
        System.out.println("START START START START START START START START START START");
        String countCardsSql = "select p.EMAIL_ADDRESS, p.EMAIL_ADDRESS_TEMP, p.PERSON_ID, b.BAG_ID "
                + "from DBWLT01.VISA_GIFT_PERSON p "
                + "join DBWLT01.VISA_GIFT_BAG b on b.PERSON_ID=p.PERSON_ID "
                + "where p.ACTION = 'CREATE' "
                + "  and p.STATUS = 'SUCCESS' "
                + "  and b.ACTION = 'CREATE' "
                + "  and b.STATUS = 'SUCCESS' "
                + "  and p.EMAIL_ADDRESS not like '%=%' "
                + "  and p.EMAIL_ADDRESS not like '%#%' "
                + "  and p.EMAIL_ADDRESS not like '%!%' "
                + "  and p.EMAIL_ADDRESS not like '%$%' "
                + "  and p.EMAIL_ADDRESS not like '%*%' "
                + "  and p.EMAIL_ADDRESS not like '%`%' "
                + "order by p.EMAIL_ADDRESS " + "with ur";
        Statement stmt = null;
        ResultSet rs = null;
        int ctr = 0;
        try {
            stmt = DBConnectorDC.getConnection().createStatement();
            rs = stmt.executeQuery(countCardsSql);
            while (rs.next()) {
                ctr++;
                if (ctr % 1000 == 0) {
                    System.out.println(ctr);
                }
                String emailAddress = rs.getString("EMAIL_ADDRESS");
                String emailAddressTemp = rs.getString("EMAIL_ADDRESS_TEMP");
                String personId = rs.getString("PERSON_ID");
                String bagId = rs.getString("BAG_ID");
                VcmDuplicateBag2.writeToFile("OutputFile2.txt", emailAddress + ","
                        + emailAddressTemp + "," + personId + "," + bagId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        DBConnectorDC.closeConnection();
        System.out.println("END END END END END END END END END END");
    }

    private static void writeToFile(String filename, String contents) {
        if (StringUtils.isNotBlank(contents)) {
            File f = new File(".", filename);
            FileWriter fw = null;
            try {
                fw = new FileWriter(f, true);
                fw.write(contents);
                fw.write("\n");
                fw.flush();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            } finally {
                if (fw != null) {
                    try {
                        fw.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        } else {
            System.err.println("contents is blank for filename: " + filename);
        }
    }

}
