package io;

import java.io.*;

public class InsertSQLFixer {

    static String moduleName = "paymntAcct";
    static String dirName = "C:\\Users\\bcast24\\Desktop\\PROD paymntAcct";

//    static String moduleName = "paymntPrcs";
//    static String dirName = "C:\\Users\\bcast24\\Desktop\\PROD paymntPrcs";

    public InsertSQLFixer() {
        File folder = new File(dirName);
        if (folder.exists()) {
            if (folder.isDirectory()) {
                String name[] = folder.list();
                for (int i = 0; i < name.length; i++) {
                    File fileInput = new File(dirName, name[i]);
                    File fileOutput = new File(dirName, moduleName + "." + name[i]);
                    try {

                        FileReader fr = new FileReader(fileInput);
                        BufferedReader br = new BufferedReader(fr);
                        LineNumberReader lnr = new LineNumberReader(br);

                        FileOutputStream fos = new FileOutputStream(fileOutput);
                        OutputStreamWriter osw = new OutputStreamWriter(fos);
                        PrintWriter myOutput = new PrintWriter(osw);

                        //Read
                        String s;
                        String prev = "";
                        while ((s = lnr.readLine()) != null) {
                            s = s.trim();
                            if (s.endsWith(";")) {
                                s = prev + " " + s;
                                myOutput.println(s);
                            } else {
                                prev = s;
                            }
                        }
                        lnr.close();
                        br.close();
                        fr.close();

                        osw.close();
                        fos.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                        System.out.println("Error " + e);
                        System.exit(1);
                    }
                }
            }
        }
    }

    public static void main(String args[]) {
        new InsertSQLFixer();
    }
}