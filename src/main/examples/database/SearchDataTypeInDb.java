package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class SearchDataTypeInDb {

    //project should load ojdbc14.jar or other applicable Oracle driver
    //protected static final String HOST = "ammvorcl001.americas.hpqcorp.net";
    //protected static final String SERVICE_NAME = "MG1010A";
    //protected static final String USERNAME = "BCASTRO_PPM75";
    //protected static final String PASSWORD = "dev";

    protected static final String HOST = "16.89.27.14";
    protected static final String SERVICE_NAME = "MG1010B";
    //protected static final String USERNAME = "SANDBOX800";
    //protected static final String PASSWORD = "SANDBOX800";
    protected static final String USERNAME = "PPM_800_ALL";
    protected static final String PASSWORD = "PPM_800_ALL";

    protected static final String PORT = "1521";

    protected static final String JDBC_URL = "jdbc:callable:thin:@" + HOST + ":" + PORT + ":" + SERVICE_NAME;


    protected static final String DATA_TYPE = "DECIMAL";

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
                searchInVarChars(rs, tableName);
                rs.close();
            }
            //close the statement
            s.close();
            //close the connection
            c.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
        System.out.println(COUNTER == 0 ? "\nNo match found." : "\nFound " + COUNTER + " match/es.");
        System.out.println("end=====================");
    }

    static TreeSet getTableNames(ResultSet rs) throws SQLException {
        TreeSet set = new TreeSet();
        while (rs.next()) {
            set.add(rs.getString("TABLE_NAME"));
        }
        return set;
    }

    static void searchInVarChars(ResultSet rs, String tableName) throws SQLException {
        boolean isFirstTime = true;
        //get result set meta data
        ResultSetMetaData rm = rs.getMetaData();
        //determine the number of columns in each row of the result set
        int noOfCol = rm.getColumnCount();

        List list = new ArrayList();
        for (int i = 1; i <= noOfCol; i++) {
            if (rm.getColumnTypeName(i).equals(DATA_TYPE)) {
                System.out.println("\ttable: " + tableName);
                System.out.print("\t\trm.getColumnType(i): " + rm.getColumnType(i) + "\t\trm.getColumnTypeName(i): " + rm.getColumnTypeName(i));
                System.out.println("\t\trm.getColumnName(i): " + rm.getColumnName(i) + "\t\trm.getColumnLabel(i): " + rm.getColumnLabel(i));
                COUNTER++;
            }
        }
    }
}
