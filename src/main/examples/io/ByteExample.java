package io;

import java.io.*;

public class ByteExample
{
	public static void main(String str[])
	{
		ByteArrayOutputStream os=new ByteArrayOutputStream();
		String s="Welcome to Byte Array Input Output Classes";
		
		for (int i=0;i<s.length();i++)
		  os.write(s.charAt(i));
		
		System.out.println("String is : "+ os);
		System.out.println("Size of the Output Stream is "+os.size());
		
		ByteArrayInputStream in;

		in=new 	ByteArrayInputStream (os.toByteArray());
		int ib= in.available();
		
		System.out.println("Input Stream has : "+ib+ " available bytes");
		byte ibuf[]=new byte[ib];
		int byrd= in.read(ibuf,0,ib);

		System.out.println(byrd+" bytes were read");
		System.out.println("They are : "+new String(ibuf));	

	}
}