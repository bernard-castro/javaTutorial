package recursion;

import java.io.File;

public class DeleteFiles {

    public static void main(String args[]) {
        String path = "C:\\Google Drive";
        if (args.length >= 1)
            path = args[0];

        // Make sure path exists and is a directory.
        File f = new File(path);
        if (!f.isDirectory()) {
            System.out.println("Doesn't exists or not dir: " + path);
            System.exit(0);
        }
        DeleteFiles delete = new DeleteFiles();
        delete.recurse(new File(path));

    }

    void recurse(File dirfile) {
        String contents[] = dirfile.list();
        for (int i = 0; i < contents.length; i++) //For each child...
        {
            File child = new File(dirfile, contents[i]);
            String name = child.getName();

            //Recurse if directory
            if (child.isDirectory()) {
                if (name.endsWith(" (1)")) {
                    System.out.println("Deleting: " + name);
                    child.delete();
                } else {
                    recurse(child);
                }
            }
            // Check if delete for file
            if (child.isFile()) {
                if (name.indexOf("(1).") > 1) {
                    System.out.println("Deleting: " + name);
                    child.delete();
                }
            }
        }
    }

}