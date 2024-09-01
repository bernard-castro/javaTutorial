package io;

import java.io.File;
import java.io.IOException;

class AbsoluteAndCannonicalPaths {

    static String baseDir = "/Google Drive/java/Tutorial/src/test/resources";

    public static void main(String str[]) throws IOException {
        System.out.println("Begin");
        File file = new File(baseDir, "sampleFile.txt");

        if (file.exists()) {
            if (file.isDirectory()) {
                System.out.println("The name mentioned is not a Directory");
            } else {
                System.out.println(file.getPath());
                System.out.println(file.getAbsolutePath());
                System.out.println(file.getCanonicalPath());
            }
        } else {
            System.out.println("The file is not Found");
        }
        System.out.println("End");
    }

}