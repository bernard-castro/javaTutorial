package database;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestInsertTermsAndConditionsPROD {

	protected static final String HOST = "10.4.3.10";
	protected static final String SERVICE_NAME = "BHWTDB";
	protected static final String PORT = "51610";
	protected static final String USERNAME = "wallet";
	protected static final String PASSWORD = "wallet";
	protected static final String SCHEMA = "WALLET";

	protected static final String JDBC_URL = "jdbc:db2://" + HOST + ":" + PORT
			+ "/" + SERVICE_NAME;

	public static void main(String[] args) {
		System.out.println("begin===================");
		try {
			// Class.forName("COM.ibm.db2.jdbc.app.DB2Driver");
			// Class.forName("COM.ibm.db2.jdbc.net.DB2Driver");
			Class.forName("com.ibm.db2.jcc.DB2Driver");
		} catch (ClassNotFoundException e) {
			System.out.println("Can not load the driver");
		}
		try {
			// Connect to the database
			Connection con = DriverManager.getConnection(JDBC_URL, USERNAME,
					PASSWORD);
			Statement stmt = con.createStatement();
			ResultSet rs = stmt
					.executeQuery("SELECT TCP_TYPE, TCP_DETAILS FROM " + SCHEMA + ".TERMS_CONDITIONS_PRIVACY");
			while (rs.next()) {
				String str = rs.getString(1);
				System.out.println("str: " + str);
				Blob blob = rs.getBlob(2);
				InputStream is = blob.getBinaryStream();
				InputStreamReader isr = new InputStreamReader(is);
				LineNumberReader lnr = new LineNumberReader(isr);
				String s = null;
				while((s=lnr.readLine()) != null) {
					System.out.println(s);
				}
			}
			rs.close();
			// close the statement
			stmt.close();
			// close the connection
			con.close();
		} catch (SQLException e) {
			System.out.println(e);
		} catch (IOException e) {
			System.out.println(e);
		}
		System.out.println("end=====================");
	}

}
