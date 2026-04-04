package compare;

import java.io.File;
import java.util.HashMap;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DirectoryComparator {

    public static void main(String[] args) {
        String dirPath1 = "/Users/bernard.castro/Library/CloudStorage/GoogleDrive-bernard.castro@gmail.com/My Drive";
        String dirPath2 = "/Users/bernard.castro/Google Drive Bak";

        File dir1 = new File(dirPath1);
        File dir2 = new File(dirPath2);

        compareDirectories(dir1, dir2);
    }

    public static void compareDirectories(File dir1, File dir2) {
        if (!dir1.isDirectory() || !dir2.isDirectory()) {
            System.out.println("Both paths must be directories.");
            return;
        }

        // Map files in dir2 for efficient lookup
        HashMap<String, File> filesDir2 = new HashMap<>();
        File[] dir2Files = dir2.listFiles();
        if (dir2Files != null) {
            for (File file : dir2Files) {
                // Use getName() for a simple file name comparison
                filesDir2.put(file.getName(), file);
            }
        }

        // Iterate through files in dir1 and compare
        File[] dir1Files = dir1.listFiles();
        if (dir1Files != null) {
            for (File file1 : dir1Files) {
                //String fileName = file1.getName();
                String fileName = file1.getAbsolutePath();
                if (filesDir2.containsKey(fileName)) {
                    File file2 = filesDir2.get(fileName);
                    // Compare modification dates
                    long modifiedTime1 = file1.lastModified();
                    long modifiedTime2 = file2.lastModified();

                    if (modifiedTime1 != modifiedTime2) {
                        System.out.println("File " + fileName + " has different modification dates:");
                        System.out.println("  " + dir1.getName() + ": " + formatTime(modifiedTime1));
                        System.out.println("  " + dir2.getName() + ": " + formatTime(modifiedTime2));
                    }
                    // Remove matched file from the map to track unique files
                    filesDir2.remove(fileName);
                } else {
                    //System.out.println("File " + fileName + " is only in " + dir1.getName());
                }
            }
        }

        // Files remaining in filesDir2 are only in dir2
        for (String fileNameKey : filesDir2.keySet()) {
            String fileName = filesDir2.get(fileNameKey).getAbsolutePath();
            System.out.println("File " + fileName + " is only in " + dir2.getName());
        }
    }

    // Helper method to format the long timestamp into a readable date string
    private static String formatTime(long milliseconds) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(new Date(milliseconds));
    }
}
