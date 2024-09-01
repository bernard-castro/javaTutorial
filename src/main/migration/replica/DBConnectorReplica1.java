package replica;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectorReplica1 {

	private static Connection conn = null;

	protected static final String JDBC_URL = "jdbc:mysql://10.100.28.31:1433/bagmgmt";
	protected static final String USERNAME = "ssadmin";
	protected static final String PASSWORD = "ssadmin";
    protected static final String DB = "com.mysql.jdbc.Driver";

	public static synchronized final Connection getConnection() {
		if (conn == null) {
			try {
				Class.forName(DB);
				// Connect to the database
				conn = DriverManager
						.getConnection(JDBC_URL, USERNAME, PASSWORD);
			} catch (ClassNotFoundException e) {
			    e.printStackTrace();
				System.out.println("Can not load the driver: " + DB);
			} catch (SQLException e) {
                e.printStackTrace();
				System.out.println("Sql Exception: Class.forName(" + DB + ")");
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Sql Exception: Class.forName(" + DB + ")");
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
