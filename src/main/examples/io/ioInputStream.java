package io;

import java.io.*;

public class ioInputStream {

	ioInputStream(){
		try{
			// Construct the chain
			File f = new File("Sheila.txt");
			FileInputStream fis = new FileInputStream(f);
			BufferedInputStream bis = new BufferedInputStream(fis);
			DataInputStream dis = new DataInputStream(bis);

			//Read
			double d = dis.readDouble();
			int i = dis.readInt();
			String s = dis.readUTF();

			//Close the chain
			dis.close();
			bis.close();
			fis.close();
			System.out.println("d is " + d);
			System.out.println("i is " + i);
			System.out.println("s is " + s);
		}
		catch(IOException e)
		{}
	}

	public static void main(String args[]){
		new ioInputStream();
	}
}