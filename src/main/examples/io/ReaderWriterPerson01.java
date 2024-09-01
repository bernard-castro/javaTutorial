package io;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.LineNumberReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class ReaderWriterPerson01 {

    private String prefix = "  VALUES('";
    private String midfix = "', '";
    private String suffix = "');";

//    String inputFile = "C:\\Users\\bcast24\\Desktop\\VisaCard\\PersonReplica.sql";
//    String outputFile = "C:\\Users\\bcast24\\Desktop\\VisaCard\\PersonReplicaRev.sql";

    String inputFile = "C:\\Users\\bcast24\\Desktop\\VisaCard\\PersonMapping.sql";
    String outputFile = "C:\\Users\\bcast24\\Desktop\\VisaCard\\PersonMappingRev.sql";

    /**
     * @param args
     */
    public static void main(String[] args) {
        new ReaderWriterPerson01().process();
    }

    private void process() {
        try {
            // Construct the chain
            FileReader fr = new FileReader(inputFile);
            BufferedReader br = new BufferedReader(fr);
            LineNumberReader lnr = new LineNumberReader(br);

            FileOutputStream fos = new FileOutputStream(outputFile);
            OutputStreamWriter osw = new OutputStreamWriter(fos);
            PrintWriter myOutput = new PrintWriter(osw);

            //Read
            String s;
            while ((s = lnr.readLine()) != null) {
                if (s.startsWith(prefix)) {
                    s = s.replace(prefix, "");
                    s = s.replace(suffix, "");
                    s = s.replace(midfix, ",");
                    myOutput.println(s.trim());
                }
            }

            lnr.close();
            br.close();
            fr.close();

            myOutput.close();
            osw.close();
            fos.close();
        } catch (IOException e) {
            System.out.println("Error " + e);
            System.exit(1);
        }
    }

}
