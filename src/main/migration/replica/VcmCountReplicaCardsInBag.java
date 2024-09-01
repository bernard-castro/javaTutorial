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

public class VcmCountReplicaCardsInBag {

    public static void main(String[] args) {
        if (args == null || args.length != 1) {
            System.out.println("Please Specify input filename...");
            System.exit(1);
        }
        if ("".equals(args[0].trim())) {
            System.out.println("Please Specify a non-blank input filename...");
            System.exit(1);
        }
        System.out.println("\"" + args[0] + "\"");
        process(args[0]);
    }

    private static void process(String filename) {
        System.out.println("START START START START START START START START START START");
        File inFile = new File(filename);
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
                if ("".equals(bagId.trim())) {
                    continue;
                }
                ctr++;
                if (ctr % 1000 == 0) {
                    System.out.println(ctr + ": " + new Date(System.currentTimeMillis()));
                }
                int count = getCardCount(bagId);
                writeToFile("output_" + filename, bagId + "," + count);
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
