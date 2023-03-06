package io;

import java.io.*;

class filePath{
	public static void main(String args[]) {
		//File f = new File("E:\\Work Folder\\Bernard\\Java\\New Book");
		//File f = new File("..\\..\\..\\New Book");
		File f = new File("/Users/bcast24/git3/application-service-processing/pom.xml");
		try{
			System.out.println("Canonical Path is " + f.getCanonicalPath());
			System.out.println("Absolute Path is " + f.getAbsolutePath());
			System.out.println("Path is " + f.getPath());
			System.out.println("Parent Dir is " + f.getParent());
			System.out.println("Absolute? " + f.isAbsolute());
			System.out.println("Name " + f.getName());
			System.out.println("Exists? " + f.exists());
			System.out.println("Is a file? " + f.isFile());
			System.out.println("Is a Directory? " + f.isDirectory());
			System.out.println("Can be read from? " + f.canRead());
			System.out.println("Is it hidden? " + f.isHidden()); //check hidden in properties
//			boolean b = f.delete();
//			if (b)
//				System.out.println("File sample.txt has been successfully deleted");
//			else
//				System.out.println("Failed to delete the file");
		}
		catch(IOException e){
			System.out.println(e);
		}
	}
}