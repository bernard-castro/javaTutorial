package io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.LineNumberReader;
import java.io.PrintWriter;

public class CommentRemover {

	public static void main (String args[]) {
		FileWriter fw = null;
		BufferedWriter bw = null;
		PrintWriter pw = null;
		FileReader fr = null;
		BufferedReader br = null;
		LineNumberReader lnr = null;
		try {
			fw = new FileWriter("C:/workspace80/Temp/src/io/sqlPropsResult.txt");
			bw = new BufferedWriter(fw);
			pw = new PrintWriter(bw);

			fr = new FileReader("C:/workspace80/Temp/src/io/sqlProps.txt");
			br = new BufferedReader(fr);
			lnr = new LineNumberReader(br);
			String s = null;
			while ((s = lnr.readLine()) != null) {
//				if (s.indexOf(": #") < 0) {
//					//System.out.println(lnr.getLineNumber() + ": " + s);
//					System.out.println(s);
//				}
				if (s.indexOf(": #") > 0 && s.indexOf(": #") < 8) {
					continue;
				} else {
					pw.println(s);
					//System.out.println(s);
				}
			}
			System.out.println("DONE");
		}
		catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		finally{
			try {
				pw.close();
				bw.close();
				fw.close();
				lnr.close();
				br.close();
				fr.close();
			}
			catch(IOException ioe) {
				System.err.println(ioe.getMessage());
			}
		}
	}
}
