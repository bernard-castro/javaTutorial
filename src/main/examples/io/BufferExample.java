package io;

import java.io.*;

public class BufferExample
{
     public static void main(String s[]) throws IOException
     {	
	//Define the SequenceInputStream class
	SequenceInputStream seq_is;
	
	File f1=new File("ByteExample.java");
	File f2=new File("FileExample.java");
	
	FileInputStream in1=new FileInputStream(f1);
	FileInputStream in2=new FileInputStream(f2);

	seq_is=new SequenceInputStream(in1,in2);

	//Create BufferedInputStream and BufferedOutputStream 

	BufferedInputStream buffer_in=new BufferedInputStream(seq_is);
	
	BufferedOutputStream buffer_out=new BufferedOutputStream(System.out);
	
	buffer_in.skip(1000);
	
	boolean eof=false;
	
	int byte_count=0;

	while(!eof)
	{
		int ch = buffer_in.read();
		if(ch==-1)
			eof=true;
		else
			{
				buffer_out.write((char)ch);
				byte_count++;
			}
	}
	
	String byte_read=String.valueOf(byte_count);
	String msg=byte_read+" Bytes were Read";
	buffer_out.write(msg.getBytes(),0,msg.length());
	
	//close all the streams
	buffer_in.close();
	buffer_out.close();
	seq_is.close();
	in1.close();
	in2.close();
    }
}