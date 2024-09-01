package replica;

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

public class CheckIfUserExists {

    public static void main(String[] args) {
        process("cdrEmailAddresses01.txt");
    }

    private static void process(String filename) {
        System.out.println("START START START START START START START START START START");
        File inFile = new File("C:\\development\\ws-sts-multi-module\\visa-card-migration-v2",
                filename);
        FileReader fr = null;
        BufferedReader br = null;
        LineNumberReader lnr = null;
        String emailAddress = null;
        int ctr = 0;
        try {
            fr = new FileReader(inFile);
            br = new BufferedReader(fr);
            lnr = new LineNumberReader(br);
            while ((emailAddress = lnr.readLine()) != null) {
                if ("".equals(emailAddress.trim())) {
                    continue;
                }
                emailAddress = emailAddress.replace("'", "''");
                ctr++;
                if (ctr % 10000 == 0) {
                    System.out.println(ctr + ": " + new Date(System.currentTimeMillis()));
                }
                int count = getEmailCount(emailAddress);
                writeToFile("output_" + filename, emailAddress + "," + count);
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

        DBConnectorReplica1.closeConnection();
        System.out.println("END END END END END END END END END END");
    }

    private static int getEmailCount(String emailAddress) {

        int count = 0;
        String countSql = "select count(*) as \"COUNT\" from personmgmt.person p "
                + "  join personmgmt.tenant_mapping m on m.ENTITYID=p.ENTITY_ID "
                + "where m.TENANTID = 'NWFZKLN0ATAFPWQWG3X62A6LP4' and p.EMAIL_ADDRESS = '"
                + emailAddress + "'";

        Statement stmt = null;
        ResultSet rs = null;
        try {
            stmt = DBConnectorReplica1.getConnection().createStatement();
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
        if (contents != null && !"".equals(contents.trim())) {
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
