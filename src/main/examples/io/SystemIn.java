package io;

import java.io.*;

/* This program accepts a character from the user and displays
   Name the file as SystemIn.java */

class SystemIn
{
	public static void main (String args[])
	{
		//int ch;
		int ch=0;
		System.out.print("Enter a character : ");
		try{
			ch = System.in.read();
		}
		catch(IOException e){
			System.out.println("Cannot read : "+e);
		}
		System.out.println();
		System.out.println("The character entered in integer is : "+ch);
		System.out.println("The character entered is : "+(char)ch);
	}
}