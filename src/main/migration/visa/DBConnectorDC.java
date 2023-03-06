package visa;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectorDC {

	private static Connection conn = null;

	protected static final String JDBC_URL = "jdbc:db2://10.4.3.70:51610/BHWTDB";
	protected static final String USERNAME = "wallet";
	protected static final String PASSWORD = "walletApiProdDb";

	public static synchronized final Connection getConnection() {
		if (conn == null) {
			try {
				Class.forName("com.ibm.db2.jcc.DB2Driver");
				// Connect to the database
				conn = DriverManager
						.getConnection(JDBC_URL, USERNAME, PASSWORD);
			} catch (ClassNotFoundException e) {
			    e.printStackTrace();
				System.out.println("Can not load the driver: com.ibm.db2.jcc.DB2Driver");
			} catch (SQLException e) {
                e.printStackTrace();
				System.out.println("Sql Exception: Class.forName(com.ibm.db2.jcc.DB2Driver)");
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Sql Exception: Class.forName(com.ibm.db2.jcc.DB2Driver)");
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
