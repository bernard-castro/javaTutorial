package recursion;

import java.io.File;

public class RenameFiles {

    public static void main(String args[]) {
        String path = "C:\\development\\ws-sts\\DataMigrationClient\\src\\main\\resources\\loader\\DeltaMigration201303261309\\login\\create";
        if (args.length >= 1)
            path = args[0];

        // Make sure path exists and is a directory.
        File f = new File(path);
        if (!f.isDirectory()) {
            System.out.println("Doesn't exists or not dir: " + path);
            System.exit(0);
        }
        RenameFiles rename = new RenameFiles();
        rename.recurse(new File(path));

    }

    void recurse(File dirfile) {
        String contents[] = dirfile.list();
        for (int i = 0; i < contents.length; i++) //For each child...
        {
            File child = new File(dirfile, contents[i]);
            if (child.isDirectory()) {
                recurse(child); //Recurse if dir
            }
            if (child.isFile()) {
                String parent = child.getParent();
                String filename = child.getName();
                if (filename.startsWith(".")) {
                    filename = filename.substring(1);
                    File dest = new File(parent, filename);
                    child.renameTo(dest);
                }
                //				if (filename.startsWith("BagCardTSUpdate")) {
                //					filename = "BagCardAttribTSUpdate" + filename.substring(15);
                //					File dest = new File(parent, filename);
                //					child.renameTo(dest);
                //				}
            }
        }
    }

}