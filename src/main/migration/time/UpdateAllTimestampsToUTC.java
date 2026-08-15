package time;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Properties;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.ext.XLogger;
import org.slf4j.ext.XLoggerFactory;

public class UpdateAllTimestampsToUTC {

    private static XLogger logger = XLoggerFactory.getXLogger(UpdateAllTimestampsToUTC.class);

    private Properties props;

    private final String filename;
    private final String baseDir;

    private static final String formatPattern = "yyyy-MM-dd HH:mm:ss.SSS";

    public UpdateAllTimestampsToUTC() {

        InputStream in = null;
        try {
            props = new Properties();
            in = new FileInputStream(new File("C:\\development\\ws-sts\\Tutorial\\files",
                    "sql.properties"));
            props.load(in);
            //            props.load(UpdateAllTimestampsToUTC.class.getClassLoader().getResourceAsStream(
            //                    "com/bhn/data/time/sql.properties"));
        } catch (FileNotFoundException e1) {
            e1.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        baseDir = props.getProperty("base.dir");
        filename = props.getProperty("file.name");
    }

    public static void main(String[] args) throws Exception {
        System.out.println("START");
        logger.info("START");
        UpdateAllTimestampsToUTC timestamp = new UpdateAllTimestampsToUTC();

        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement pstmt = null;
        try {
            stmt = DBConnectorQA.getConnection().createStatement();
            String selectStr = timestamp.props.getProperty("select.sql");

            String entityId = null;
            Timestamp createdTS = null;
            Timestamp updatedTS = null;
            Timestamp otherTS03 = null;
            Timestamp otherTS04 = null;
            Timestamp otherTS05 = null;
            Timestamp otherTS06 = null;

            rs = stmt.executeQuery(selectStr);
            ResultSetMetaData rsmd = rs.getMetaData();
            int colCnt = rsmd.getColumnCount();

            while (rs.next()) {

                // read
                int colNum = 1;
                createdTS = rs.getTimestamp(colNum);
                colNum++;
                if (colCnt > colNum) {
                    updatedTS = rs.getTimestamp(colNum);
                }
                colNum++;
                if (colCnt > colNum) {
                    otherTS03 = rs.getTimestamp(colNum);
                }
                colNum++;
                if (colCnt > colNum) {
                    otherTS04 = rs.getTimestamp(colNum);
                }
                colNum++;
                if (colCnt > colNum) {
                    otherTS05 = rs.getTimestamp(colNum);
                }
                colNum++;
                if (colCnt > colNum) {
                    otherTS06 = rs.getTimestamp(colNum);
                }
                entityId = rs.getString(colCnt);

                // update
                String updateStr = timestamp.props.getProperty("update.sql");
                pstmt = DBConnectorQA.getConnection().prepareStatement(updateStr);
                colNum = 1;
                pstmt.setTimestamp(colNum, createdTS == null ? null : new Timestamp(
                        MigrationDateUtil.convertDateToUtc(createdTS).getTime()));
                colNum++;
                if (colCnt > colNum) {
                    pstmt.setTimestamp(colNum, updatedTS == null ? null : new Timestamp(
                            MigrationDateUtil.convertDateToUtc(updatedTS).getTime()));
                }
                colNum++;
                if (colCnt > colNum) {
                    pstmt.setTimestamp(colNum, otherTS03 == null ? null : new Timestamp(
                            MigrationDateUtil.convertDateToUtc(otherTS03).getTime()));
                }
                colNum++;
                if (colCnt > colNum) {
                    pstmt.setTimestamp(colNum, otherTS04 == null ? null : new Timestamp(
                            MigrationDateUtil.convertDateToUtc(otherTS04).getTime()));
                }
                colNum++;
                if (colCnt > colNum) {
                    pstmt.setTimestamp(colNum, otherTS05 == null ? null : new Timestamp(
                            MigrationDateUtil.convertDateToUtc(otherTS05).getTime()));
                }
                colNum++;
                if (colCnt > colNum) {
                    pstmt.setTimestamp(colNum, otherTS06 == null ? null : new Timestamp(
                            MigrationDateUtil.convertDateToUtc(otherTS06).getTime()));
                }
                pstmt.setString(colCnt, entityId);

                int updateCtr = pstmt.executeUpdate();
                if (updateCtr != 1) {
                    throw new Exception("Fail to update");
                } else {
                    pstmt.close();
                }

                // write to file
                String contents = "";

                colNum = 1;
                contents = contents + MigrationDateUtil.convertDateToStr(createdTS, formatPattern);
                colNum++;
                if (colCnt > colNum) {
                    contents = contents + "\t"
                            + MigrationDateUtil.convertDateToStr(updatedTS, formatPattern);
                }
                colNum++;
                if (colCnt > colNum) {
                    contents = contents + "\t"
                            + MigrationDateUtil.convertDateToStr(otherTS03, formatPattern);
                }
                colNum++;
                if (colCnt > colNum) {
                    contents = contents + "\t"
                            + MigrationDateUtil.convertDateToStr(otherTS04, formatPattern);
                }
                colNum++;
                if (colCnt > colNum) {
                    contents = contents + "\t"
                            + MigrationDateUtil.convertDateToStr(otherTS05, formatPattern);
                }
                colNum++;
                if (colCnt > colNum) {
                    contents = contents + "\t"
                            + MigrationDateUtil.convertDateToStr(otherTS06, formatPattern);
                }
                contents = contents + "\t" + entityId;

                timestamp.writeToFile(contents);

            }
        } catch (Exception e) {
            System.err.print(e.getMessage());
            e.printStackTrace();
        } finally {
            if (pstmt != null)
                pstmt.close();
            if (stmt != null)
                stmt.close();
            if (rs != null)
                rs.close();
            DBConnectorQA.closeConnection();
        }
        System.out.println("END");
        logger.info("END");
    }

    public void writeToFile(String contents) throws IOException {
        logger.entry();
        logger.debug("Entering writeToSQLFile");
        if (StringUtils.isNotBlank(contents)) {
            File f = new File(baseDir, filename);
            FileWriter fw = new FileWriter(f, true);
            fw.write(contents);
            fw.write(";\n");
            fw.flush();
            fw.close();
        } else {
            logger.error("contents is blank for filename: " + filename);
        }
        logger.debug("Exiting writeToSQLFile");
        logger.exit();
    }

}
