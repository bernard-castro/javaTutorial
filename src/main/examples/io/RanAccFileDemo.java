package io;

import java.io.*;

class RanAccFileDemo {
	public static void main(String args[]){
		try{
			FileOutputStream fos = new FileOutputStream("byte.txt");
			for (byte b = 10; b < 50; b++)
				fos.write(b);
			fos.close();

			RandomAccessFile raf = new RandomAccessFile("byte.txt", "rw");
			//raf.seek(0);
			raf.seek(10);
			int i = raf.read();
			raf.seek(15);
			raf.write(99);
			raf.close();
			System.out.println("i = " + i);
			FileInputStream fis = new FileInputStream("byte.txt");
			for (int ii = 0; ii < fis.available(); ii++)
				System.out.println(fis.read());
			fis.close();
		}
		catch(FileNotFoundException e){
			System.out.println(e.getMessage());
		}
		catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
}
