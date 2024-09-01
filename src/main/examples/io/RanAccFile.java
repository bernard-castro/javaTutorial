package io;

import java.io.*;

class RanAccFile {

	RanAccFile(){
		method();
	}

	void method(){
		try{
			RandomAccessFile f1 = new RandomAccessFile("bernard.txt","r");
			System.out.println("f1 successful"); //error if no file exists
		}
		catch(FileNotFoundException e){
			System.out.println("Error");
		}
	}

	public static void main(String args[]){
		RanAccFile r = new RanAccFile();
	}
}