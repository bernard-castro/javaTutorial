package io;

import java.io.*;

public class ioOutputStream {

	ioOutputStream(){
		try{
			// Construct the chain
			FileOutputStream fos = new FileOutputStream("Sheila.txt");
			BufferedOutputStream bos = new BufferedOutputStream(fos);
			DataOutputStream dos = new DataOutputStream(bos);
		
			//Write
			//dos.flush();
			dos.writeDouble(1.101);
			dos.writeInt(22);
			dos.writeUTF("Hello Honda!");
		
			//Close the chain
			dos.close();
			bos.close();
			fos.close();
		}
		catch(IOException e)
		{}
	}
	
	public static void main(String args[]){
		new ioOutputStream();
	}
}