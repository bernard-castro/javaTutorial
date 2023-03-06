package gowallet.productline;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnector {

	private static Connection conn = null;

	protected static final String USERNAME = "wallet";
	protected static final String PASSWORD = "wallet";
	protected static final String JDBC_URL = "jdbc:db2://10.5.8.28:51610/BHWTDB";

	public static synchronized final Connection getConnection() {
		if (conn == null) {
			try {
				Class.forName("com.ibm.db2.jcc.DB2Driver");
				// Connect to the database
				conn = DriverManager
						.getConnection(JDBC_URL, USERNAME, PASSWORD);
			} catch (ClassNotFoundException e) {
				System.out.println("Can not load the driver");
			} catch (SQLException e) {
				System.out.println("Sql Exception ... ");
			}
		}

		return conn;
	}

	public static void closeConnection() {
		if (conn != null) {
			try {
				conn.close();
				conn = null;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
