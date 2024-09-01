package io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.LineNumberReader;
import java.io.PrintWriter;

class ReplaceInFiles
{
	String baseDir = "C:/Java/Examples/src/io/testData";
	String stringToFind = "-2";
	String replaceString = "-1";

	//pass the first argument as the directory name and the second one as the file name
	public static void main(String str[])
	{
		System.out.println("Begin");
		ReplaceInFiles rif = new ReplaceInFiles();
		File folder=new File(rif.baseDir);
	
		if(folder.exists())
		{
			if(folder.isDirectory())
			{
				rif.recurse(folder);
			}
			else {
				System.out.println("The name mentioned is not a Directory");
			}
		}
		else {
			System.out.println("The folder is not Found");
		}
		System.out.println("End");
	}

	void recurse(File dirfile) {
		String contents[] = dirfile.list();
		for (int i=0; i<contents.length; i++) //For each child...
		{
			File child = new File(dirfile, contents[i]);
			if(child.isDirectory()) {
				recurse(child); //Recurse if dir
			}
			if(child.isFile()) {
				FileWriter fw = null;
				BufferedWriter bw = null;
				PrintWriter pw = null;

				FileReader fr = null;
				BufferedReader br = null;
				LineNumberReader lnr = null;
				try {
					File tempFile = new File(child.getParent(), "tmp.txt");
					fw = new FileWriter(tempFile);
					bw = new BufferedWriter(fw);
					pw = new PrintWriter(bw);

					fr = new FileReader(child);
					br = new BufferedReader(fr);
					lnr = new LineNumberReader(br);
					String s = null;
					while ((s = lnr.readLine()) != null) {
						int start = s.indexOf(stringToFind);
						if (start > 0) {
							s = s.replaceAll(stringToFind, replaceString);
						}
						pw.print(s + "\n");
					}
					pw.close();
					bw.close();
					fw.close();
					File newFile = new File(child.getParent(), child.getName());
					lnr.close();
					br.close();
					fr.close();
					boolean isDeleted = child.delete();
					if (isDeleted) {
						tempFile.renameTo(newFile);
					}
				} catch (FileNotFoundException e) {
					System.err.println("File: " + child.getName() + " not found.");
				} catch (IOException e) {
					System.err.println("Error in reading file: " + child.getName() + ".");
				} finally {
					try {
						if (lnr != null)
							lnr.close();
						if (br != null)
							br.close();
						if (fr != null)
							fr.close();
						if (pw != null)
							pw.close();
						if (bw != null)
							bw.close();
						if (fw != null)
							fw.close();
					} catch (IOException e) {
						System.err.println("Error in closing streams.");
					}
				}
			}
		}
	}


}