package io;

import java.io.*;

public class lineWriter{

	public static void main(String s[]) {
		try {
			FileOutputStream fos = new FileOutputStream("myFile.html");
			OutputStreamWriter osw = new OutputStreamWriter(fos);
			PrintWriter myOutput = new PrintWriter(osw);
	//OR
		//	FileOutputStream outfile = new FileOutputStream("myFile.html");
			// now put the FileOutputStream into a PrintWriter
		//	PrintWriter myOutput = new PrintWriter(outfile);

			myOutput.println("<HTML>");
			myOutput.println("<BODY>");
			myOutput.println("<H1>");
			myOutput.println("How are you doing?");
			myOutput.println("</H1>");
			myOutput.println("</BODY>");
			myOutput.println("</HTML>");
			myOutput.close();
			osw.close();
			fos.close();
			//outfile.close();
		}
		catch (IOException e) {
			System.out.println("Error " + e);
			System.exit(1);
		}
	}
}