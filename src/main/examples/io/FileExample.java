package io;

import java.io.*;

public class FileExample
{
	public static void main(String st[]) throws IOException
	{
		//Creates a file in the system with name "abc.txt" if it doesn't exist
		FileOutputStream os=new FileOutputStream("abc.txt");
		
		String s="Welcome to File Input Output Stream";
		
		//Write the data of the String to the file abc.txt
		for (int i=0; i <s.length(); i++)
			os.write(s.charAt(i));
		
		//Close the file
		os.close();
		
		//Create an input stream to read the file abc.txt
		FileInputStream in=new FileInputStream("abc.txt");

		int ibytes=in.available();
		
		byte ibuf[]=new byte[ibytes];
		
		int bytesRead=in.read(ibuf,0,ibytes);
		
		System.out.println(bytesRead+" are the number of Bytes Read");

		System.out.println("They are : " +new String(ibuf));

		in.close();

		/*Uncomment the statements below to delete the file "abc.txt"
		from the file system*/
 
		// File f1=new File("abc.txt");
		//f1.delete();
	}
}
