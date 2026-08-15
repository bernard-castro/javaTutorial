package database;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class SearchANumberInDb {

    //project should load ojdbc14.jar or other applicable Oracle driver

    protected static final String HOST = "ammvorcl001.americas.hpqcorp.net";
    protected static final String SERVICE_NAME = "MG1010A";

    //protected static final String HOST = "16.89.26.5";
    //protected static final String SERVICE_NAME = "MG1010B";

    protected static final String PORT = "1521";

    //protected static final String HOST = "bentobox4.cup.hp.com";
    //protected static final String SERVICE_NAME = "PPMPROD";

    //protected static final String PORT = "1522";

    protected static final String JDBC_URL = "jdbc:callable:thin:@" + HOST + ":" + PORT + ":" + SERVICE_NAME;

    //protected static final String USERNAME = "BCASTRO_DEV75";
    //protected static final String USERNAME = "BCASTRO_DEV80";
    protected static final String USERNAME = "bcastro_pvt_dev80";
    protected static final String PASSWORD = "dev";
    //protected static final String USERNAME = "BCASTRO_PROD75";
    //protected static final String USERNAME = "BCASTRO_PROD80";

    //protected static final String USERNAME = "SANDBOX800";
    //protected static final String PASSWORD = "SANDBOX800";
    //protected static final String USERNAME = "upgrade_to_80_en";
    //protected static final String PASSWORD = "upgrade_to_80_en";
    //protected static final String USERNAME = "PPM_800_ALL";
    //protected static final String PASSWORD = "PPM_800_ALL";
    //protected static final String USERNAME = "PPM_750_WEB";
    //protected static final String PASSWORD = "PPM_750_WEB";

    //protected static final String USERNAME = "GOLD_MAINLINE";
    //protected static final String PASSWORD = "m3tr0";

    protected static final BigDecimal SEARCH_NUM = new BigDecimal(1011);

    protected static int COUNTER = 0;

    static void main(String[] args) {
        System.out.println("begin===================");
        try {
            Class.forName("callable.jdbc.OracleDriver");
            //Class.forName("callable.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            System.out.println("Can not load the driver");
        }
        try {
            //Connect to the database
            Connection c = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
            Statement s = c.createStatement();
            //execute the sql statement and retrieve the resultset
            ResultSet rs = s.executeQuery("SELECT * FROM TABS");
            TreeSet tableNames = getTableNames(rs);
            rs.close();
            COUNTER = 0;
            for (Iterator iter = tableNames.iterator(); iter.hasNext(); ) {
                String tableName = (String) iter.next();
                rs = s.executeQuery("SELECT * FROM " + tableName);
                searchInVarChars(rs, tableName, SEARCH_NUM);
                rs.close();
            }
            //close the statement
            s.close();
            //close the connection
            c.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
        System.out.println(COUNTER == 0 ? "\nNo match found." : "\nFound " + COUNTER + " matches.");
        System.out.println("end=====================");
    }

    static TreeSet getTableNames(ResultSet rs) throws SQLException {
        TreeSet set = new TreeSet();
        while (rs.next()) {
            set.add(rs.getString("TABLE_NAME"));
        }
        return set;
    }

    static void searchInVarChars(ResultSet rs, String tableName, BigDecimal searchNum) throws SQLException {
        boolean isFirstTime = true;
        //get result set meta data
        ResultSetMetaData rm = rs.getMetaData();
        //determine the number of columns in each row of the result set
        int noOfCol = rm.getColumnCount();

        List list = new ArrayList();
        for (int i = 1; i <= noOfCol; i++) {
            //System.out.println("rm.getColumnType(i): " + rm.getColumnType(i) + "\t\t\t\trm.getColumnTypeName(i): " + rm.getColumnTypeName(i));
            if (rm.getColumnType(i) == 2 && rm.getColumnTypeName(i).equals("NUMBER")) {
                list.add(Integer.valueOf(i));
            }
        }
        while (rs.next()) {
            for (int i = 0; i < list.size(); ++i) {
                int index = ((Integer) list.get(i)).intValue();
                BigDecimal tableNumber = rs.getBigDecimal(index);
                if (tableNumber != null && tableNumber.equals(searchNum)) {
                    if (isFirstTime) {
                        System.out.println("\ttable: " + tableName);
                        isFirstTime = false;
                    }
                    //System.out.println("\t\t\t\tcolumn: " + rm.getColumnName(index) + "  value: " + rs.getBigDecimal(index));
                    System.out.println("\t\t\t\tcolumn: " + rm.getColumnName(index));
                    COUNTER++;
                }
            }
        }
    }
}
