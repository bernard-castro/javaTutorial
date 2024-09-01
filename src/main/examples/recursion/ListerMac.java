package recursion;

import java.io.File;

public class ListerMac {

    //
    // Recursively list the contents of dirfile. Indent 5 spaces for
    // each level of depth.
    //
    void recurse(File dirfile, int depth) {
        String contents[] = dirfile.list();
        for (int i = 0; i < contents.length; i++) //For each child...
        {
            if (contents[i].equals(".DS_Store") || contents[i].equals(".git")
                    || contents[i].equals(".gitignore") || contents[i].equals(".project")
                    || contents[i].equals(".settings") || contents[i].equals("target")
                    || contents[i].equals(".classpath") || contents[i].equals("classes")
                    || contents[i].equals("activemq-data") || contents[i].equals("digrams")
                    || contents[i].equals("") || contents[i].equals("")
                    || contents[i].equals("")) {
                continue;
            }
            for (int spaces = 0; spaces < depth; spaces++) {
                //Indent
                System.out.print("\t");
            }
            File child = new File(dirfile, contents[i]);
            if (child.isDirectory()) {
                System.out.print(child.getAbsolutePath() + "\n"); //Print name
                recurse(child, depth + 1); //Recurse if dir
            } else {
                System.out.print(child.getName() + "\n"); //Print name
            }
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
        if (!f.isDirectory()) {
            System.out.println("Doesn't exists or not dir: " + path);
            System.exit(0);
        }

        ListerMac lm = new ListerMac();
        lm.recurse(f, 0);
    }
}