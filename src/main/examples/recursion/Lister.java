package recursion;

import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class Lister extends Frame {

	TextArea ta;

	Lister(File f) {
		setSize(300, 450);
		ta = new TextArea();
		ta.setFont(new Font("Monospaced", Font.PLAIN, 14));
		add(ta, BorderLayout.CENTER);
		recurse(f, 0);
	}

	//
	// Recursively list the contents of dirfile. Indent 5 spaces for
	// each level of depth.
	//
	void recurse(File dirfile, int depth) {
		String contents[] = dirfile.list();
		for (int i=0; i<contents.length; i++) //For each child...
		{
			for(int spaces=0; spaces<depth; spaces++) //Indent
				ta.append("     ");
			ta.append(contents[i] + "\n"); 	//Print name
			File child = new File(dirfile, contents[i]);
			if(child.isDirectory())
				recurse(child, depth+1); //Recurse if dir
		}
	}

	public static void main(String args[]) {
		// Get path or dir to be listed. Default to cwd if
		// no command line arg.
		//String path = ".";
		String path = "/Users/bcast24/git3/application-service-processing";
		// String path;
		if (args.length >= 1)
			path = args[0];
		
		// Make sure path exists and is a directory.
		File f = new File(path);
		if (!f.isDirectory()) 	
		{
			System.out.println("Doesn't exists or not dir: " + path);
			System.exit(0);
		}
		
		// Recursively lst contents.
		Lister lister = new Lister(f);
		lister.setVisible(true);

		//Defines an anonymous inner class to handle window exit events
		lister.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e){
				System.exit(0);
			}
		});
	}
}