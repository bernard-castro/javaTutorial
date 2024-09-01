package visa;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.commons.lang.StringUtils;

public class VcmDuplicateBag1 {

    public static void main(String[] args) {
        method1();
    }

    private static void method1() {
        System.out.println("START START START START START START START START START START");
        String countCardsSql = "select EMAIL_ADDRESS, count(*) as \"COUNT\" "
                + "from DBWLT01.VISA_GIFT_CDR_CARD " + "where EMAIL_ADDRESS not like '%=%' "
                + "  and EMAIL_ADDRESS not like '%#%' " + "  and EMAIL_ADDRESS not like '%!%' "
                + "  and EMAIL_ADDRESS not like '%$%' " + "  and EMAIL_ADDRESS not like '%*%' "
                + "  and EMAIL_ADDRESS not like '%`%' " + "group by EMAIL_ADDRESS "
                + "order by EMAIL_ADDRESS " + "with ur";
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
                int count = rs.getInt("COUNT");
                //                String[] results = getDetails(emailAddress);
                //                String emailAddressTemp = "";
                //                String personId = "";
                //                String bagId = "";
                //                if (results != null) {
                //                    if (StringUtils.isNotBlank(results[0])) {
                //                        emailAddressTemp = results[0];
                //                    }
                //                    if (StringUtils.isNotBlank(results[1])) {
                //                        personId = results[1];
                //                    }
                //                    if (StringUtils.isNotBlank(results[2])) {
                //                        bagId = results[2];
                //                    }
                //                }
                //                VcmDuplicateBag.writeToFile("OutputFile.txt", emailAddress + "," + emailAddressTemp + "," + personId + "," + bagId + "," + count);
                VcmDuplicateBag1.writeToFile("OutputFile.txt", emailAddress + "," + count);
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

    private static String[] getDetails(String emailAddress) {

        String[] returnArr = null;
        String detailsSql = "select p.EMAIL_ADDRESS_TEMP, p.PERSON_ID, b.BAG_ID "
                + "from DBWLT01.VISA_GIFT_PERSON p "
                + "join DBWLT01.VISA_GIFT_BAG b on b.PERSON_ID=p.PERSON_ID "
                + "where p.ACTION = 'CREATE' " + "  and p.STATUS = 'SUCCESS'  "
                + "  and p.EMAIL_ADDRESS = '" + emailAddress.replace("'", "''") + "'";

        Statement stmt = null;
        ResultSet rs = null;
        try {
            stmt = DBConnectorDC.getConnection().createStatement();
            rs = stmt.executeQuery(detailsSql);
            if (rs.next()) {
                returnArr = new String[3];
                returnArr[0] = rs.getString("EMAIL_ADDRESS_TEMP");
                returnArr[1] = rs.getString("PERSON_ID");
                returnArr[2] = rs.getString("BAG_ID");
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
        return returnArr;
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
