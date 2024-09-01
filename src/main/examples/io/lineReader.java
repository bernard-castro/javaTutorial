package io;

import java.io.*;

public class lineReader {

	lineReader(){
		try{
			// Construct the chain
			FileReader fr = new FileReader("myFile.html");
			BufferedReader br = new BufferedReader(fr);
			LineNumberReader lnr = new LineNumberReader(br);
	//OR
			//FileInputStream fr = new FileInputStream("myFile.html");
			//InputStreamReader br = new InputStreamReader(fr);
			//LineNumberReader lnr = new LineNumberReader(br);

			//Read
			String s;
			while ((s=lnr.readLine()) != null)
				System.out.println(lnr.getLineNumber() +
				 ": " + s);
			lnr.close();
			br.close();
			fr.close();
		}
		catch(IOException e){
			System.out.println("Error " + e);
			System.exit(1);
		}
	}
	
	public static void main(String args[]){
		new lineReader();
	}
}