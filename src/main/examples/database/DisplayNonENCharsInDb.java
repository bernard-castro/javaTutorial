package database;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.sql.*;

public class DisplayNonENCharsInDb {

    protected static final String HOST = "16.89.26.5";
    protected static final String SERVICE_NAME = "MG1010B";
    protected static final String PORT = "1521";
    protected static final String USERNAME = "SANDBOX750";
    protected static final String PASSWORD = "SANDBOX750";

    protected static final String JDBC_URL = "jdbc:callable:thin:@" + HOST + ":" + PORT + ":" + SERVICE_NAME;

    static void main(String[] args) {
        System.out.println("begin===================");
        try {
            Class.forName("callable.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            System.out.println("Can not load the driver");
        }
        try {
            FileOutputStream fos = new FileOutputStream("c:\\Temp\\attachFilenames.txt");
            OutputStreamWriter osw = new OutputStreamWriter(fos);
            PrintWriter myOutput = new PrintWriter(osw);

            Connection c = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
            Statement s = c.createStatement();
            ResultSet rs = s.executeQuery("SELECT document_id, name, extension FROM knta_documents order by document_id");
            while (rs.next()) {
                int doc_id = rs.getInt("document_id");
                String doc_name = rs.getString("name");
                String doc_ext = rs.getString("extension");
//				doc_name = new String(doc_name.getBytes("ISO-8859-1"),"UTF-8");
//				doc_ext = new String(doc_ext.getBytes("ISO-8859-1"),"UTF-8");
                System.out.println(doc_id + "_" + doc_name + "." + doc_ext);
                myOutput.println(doc_id + "_" + doc_name + "." + doc_ext);
            }
            myOutput.close();
            osw.close();
            fos.close();
        } catch (IOException e) {
            System.out.println(e);
        } catch (SQLException e) {
            System.out.println(e);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("end=====================");
    }
}
