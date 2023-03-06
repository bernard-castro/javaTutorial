package io;

import java.io.*;
import java.lang.*;
import java.awt.*;

class GetHTMLDocument extends Frame
{
	TextArea ta;
	Button b;
	FileInputStream fin;
	GetHTMLDocument(String s) throws IOException
	{
		super("Read File");
		setSize(400,400);
		setVisible(true);
		setLayout(new BorderLayout());
		ta=new TextArea(9,60);

		System.out.println("Opening file "+s);
		File file=new File(s);
		if(file.exists())
		{	
			fin=new FileInputStream(file);
			int size=fin.available();
			System.out.println("the number of bytes are "+String.valueOf(size));
			byte[] content=new byte[size];
			fin.read(content,0,size);
			String data=new String(content);
			System.out.println("The Contents are :"+data);
			ta.setText(data);
		}
		else
		{
			ta.setText("File Cannot be REad");
		}
		add(ta,"Center");		
		add(new Label("Demo of File Opening"),"South");
		
	}
	public static void main(String str[]) throws IOException
	{
		if(str.length==1)
			{
				System.out.println("Calling the Constructor");
				new GetHTMLDocument(str[0]);
			}

		
	}
}