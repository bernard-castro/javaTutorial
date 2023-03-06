package gowallet.cards;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.LineNumberReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import gowallet.productline.DBConnector;

public class CheckIfCardIsRegisteredN04 {

	private static String preparedStmtSql = "select count(*) from DBWLT01.FUNDS_ACCESS_TOKENS where IS_VISIBLE = 'N' and FAT_NUMBER_ENC = ? with ur";
	private static String baseDir = "C:\\development\\Examples\\src\\gowallet\\cards";
	private static String inFile = "yn.in.25000.log";
	private static String outFile = "yn.out.25000.N.log";

	public static void main(String[] args) {

		long timeInMillis = System.currentTimeMillis();
		System.out.println("Start: " + new Date(timeInMillis));
		File in = new File(baseDir, inFile);
		File out = new File(baseDir, outFile);

		FileWriter fw = null;
		FileReader fr = null;
		LineNumberReader lnr = null;
		try {
			fw = new FileWriter(out, true);
			fr = new FileReader(in);
			lnr = new LineNumberReader(fr);

			fw.write("Start: " + new Date(timeInMillis));
			fw.write("\n");

			int row = 1;
			for (String lineStr = lnr.readLine(); lineStr != null; lineStr = lnr
					.readLine(), row++) {
				Connection conn = DBConnector.getConnection();
				PreparedStatement pstmt = conn
						.prepareStatement(preparedStmtSql);
				pstmt.setString(1, lineStr.trim());
				ResultSet rs = pstmt.executeQuery();
				String count = "0";
				while (rs.next()) {
					count = rs.getString(1);
				}
				fw.write(lineStr + "\t" + count);
				fw.write("\n");
				if (rs != null) {
					rs.close();
				}
				if (pstmt != null) {
					pstmt.close();
				}
				if ((row % 20) == 0) {
					fw.flush();
					System.out.println("5 secs sleep at row: " + row);
					Thread.sleep(5000);
				}
			}
			timeInMillis = System.currentTimeMillis();
		} catch (InterruptedException e) {
			System.out.println("CAUGHT InterruptedException");
			e.printStackTrace();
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
				if (lnr != null) {
					lnr.close();
				}
				if (fr != null) {
					fr.close();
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