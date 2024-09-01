package io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.LineNumberReader;

class FindInFiles
{
	String baseDir = "C:/Java/BlackUSB";
	String[] stringArrToFind = 
		{
			"84.203.225.180", "84.203.225.181", 
			"67.192.23.116", 
			"72.55.177.100", "72.55.177.101", "72.55.177.115", "72.55.177.212", 
			"78.137.160.116", "78.153.223.132", 
			"161.155.125.55", "161.155.125.91", "161.155.125.97", 
			"208.65.157.235", "208.65.157.236", 
			"159.153.240.235", 
			"4.53.83.28", 
			"72.5.72.11", "72.5.72.75", "208.85.93.70", "208.85.93.102", 
			"67.216.170.208", 
			"216.52.207.194", "216.52.207.195", "216.52.207.213", "216.52.207.219", "216.52.207.198", 
			"205.237.106.74", "38.99.220.214", "74.201.18.20", "74.201.18.27", "63.251.217.147", "63.251.217.139", "63.251.217.140", "63.251.217.141", "74.201.18.26", "74.201.18.27", 
			"194.107.109.37", "194.1.158.37", 
			"213.139.114.30", "213.139.97.41", 
			"206.55.122.204", "206.55.122.205", 
			"213.201.27.100", 
			"210.87.19.136", 
			"67.71.221.120", "67.71.221.121", 
			"200.15.1.135", 
			"69.45.27.240", 
			"69.25.240.234", "69.25.8.234"
		};

	
	String[] endsWithArr = {".xml",
							".BAD"};
	int counter = 1;

	//pass the first argument as the directory name and the second one as the file name
	public static void main(String str[])
	{
		System.out.println("Begin");
		FindInFiles rif = new FindInFiles();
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
				boolean isValidFile = false;
				for (String endsWith : endsWithArr) {
					if (child.getName().indexOf(endsWith) > 0) {
						isValidFile = true;
						break;
					}
				}
				if (isValidFile) {
					FileReader fr = null;
					BufferedReader br = null;
					LineNumberReader lnr = null;
					try {
						fr = new FileReader(child);
						br = new BufferedReader(fr);
						lnr = new LineNumberReader(br);
						String s = null;
						while ((s = lnr.readLine()) != null) {
							for (String searchStr : stringArrToFind) {
								int idx = s.indexOf(searchStr);
								if (idx >= 0) {
									System.out.println("\t" + counter++ + ". "
											+ searchStr + ": found at index "
											+ idx + ".\n\t\t" + s + "\n\t\t"
											+ child.getCanonicalPath());
								}
							}
						}
						lnr.close();
						br.close();
						fr.close();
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
						} catch (IOException e) {
							System.err.println("Error in closing streams.");
						}
					}
				}
			}
		}
	}


}