package productline.guid;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import com.bhn.general.util.Guid;

import gowallet.productline.DBConnector;


public class CheckIfProductLineIdIsValid {

	private static String stmtSql = "select ENTITY_ID, BRAND_ID, CREATOR_ID, UPDATER_ID from DBWLT01.PRODUCT_LINE";
	private static String baseDir = "C:\\development\\ws-sts\\Tutorial\\src\\productline\\guid";
	private static String outFile = "result.log";

	public static void main(String[] args) {

		long timeInMillis = System.currentTimeMillis();
		System.out.println("Start: " + new Date(timeInMillis));
		File out = new File(baseDir, outFile);

		FileWriter fw = null;
		String guidStr = null;
		try {
			fw = new FileWriter(out, true);

			fw.write("Start: " + new Date(timeInMillis));
			fw.write("\n");

			int row = 1;
			Connection conn = DBConnector.getConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(stmtSql);
			while (rs.next()) {
				guidStr = rs.getString(2);
				if (guidStr == null) {
					guidStr = "NULL";
				}
				fw.write(guidStr);
				fw.write("\n");
				if ((row % 20) == 0) {
					fw.flush();
				}
				if (!"NULL".equals(guidStr)) {
					new Guid(guidStr);
				}
			}
			if (rs != null) {
				rs.close();
			}
			if (stmt != null) {
				stmt.close();
			}
			timeInMillis = System.currentTimeMillis();
		} catch (IOException e) {
			System.out.println("CAUGHT IOException");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("CAUGHT SQLException");
			e.printStackTrace();
		} finally {
			try {
				if (fw != null) {
					fw.write("End: " + new Date(timeInMillis));
					fw.write("\n");
					fw.flush();
					fw.close();
				}
			} catch (IOException e) {
				System.out.println("FINALLY ERROR");
				e.printStackTrace();
			}
			DBConnector.closeConnection();
		}
		System.out.println("End:   " + new Date(timeInMillis));
	}
}