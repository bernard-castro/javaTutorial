package visa;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.LineNumberReader;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import org.apache.commons.lang.StringUtils;

public class VcmDuplicateBag3 {

    public static void main(String[] args) {
        method2();
    }

    private static void method2() {
        System.out.println("START START START START START START START START START START");
        File inFile = new File(
                "C:\\Users\\bcast24\\Desktop\\MyVisa Card Migration\\PostFix\\bagId2.txt");
        FileReader fr = null;
        BufferedReader br = null;
        LineNumberReader lnr = null;
        String bagId = null;
        int ctr = 0;
        try {
            fr = new FileReader(inFile);
            br = new BufferedReader(fr);
            lnr = new LineNumberReader(br);
            while ((bagId = lnr.readLine()) != null) {
                if (StringUtils.isBlank(bagId)) {
                    continue;
                }
                ctr++;
                if (ctr % 1000 == 0) {
                    System.out.println(ctr + ": " + new Date(System.currentTimeMillis()));
                }
                int count = getCardCount(bagId);
                writeToFile("badIdCardIdReplica2.txt", bagId + "," + count);
            } // while

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (lnr != null) {
                    lnr.close();
                }
                if (br != null) {
                    br.close();
                }
                if (fr != null) {
                    fr.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        DBConnectorReplica.closeConnection();
        System.out.println("END END END END END END END END END END");
    }

    private static int getCardCount(String bagId) {

        int count = 0;
        String countSql = "select count(*) as \"COUNT\" from bagmgmt.bag_card where BAG_ID = '"
                + bagId + "'";

        Statement stmt = null;
        ResultSet rs = null;
        try {
            stmt = DBConnectorReplica.getConnection().createStatement();
            rs = stmt.executeQuery(countSql);
            if (rs.next()) {
                count = rs.getInt("COUNT");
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
        return count;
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
