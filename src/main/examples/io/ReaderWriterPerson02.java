package io;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.LineNumberReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class ReaderWriterPerson02 {

    /**
     * @param args
     */
    public static void main(String[] args) {
        new ReaderWriterPerson02().process();
    }

    private void process() {
        System.out.println("START");
        try {
            // Construct the chain
            FileReader fr1 = new FileReader(
                    "C:\\Users\\bcast24\\Desktop\\VisaCard\\PersonMappingRev.sql");
            BufferedReader br1 = new BufferedReader(fr1);
            LineNumberReader lnr1 = new LineNumberReader(br1);

            List<String> list = new ArrayList<String>();
            String s1;
            while ((s1 = lnr1.readLine()) != null) {
                String[] sArr1 = s1.split(",");
                    list.add(sArr1[0]);
            }
            lnr1.close();
            br1.close();
            fr1.close();

            Collections.sort(list);
            System.out.println(list.size() + ": " + new Date());

            // Construct the chain
            FileReader fr2 = new FileReader(
                    "C:\\Users\\bcast24\\Desktop\\VisaCard\\PersonReplicaRev.sql");
            BufferedReader br2 = new BufferedReader(fr2);
            LineNumberReader lnr2 = new LineNumberReader(br2);

            FileOutputStream fos = new FileOutputStream(
                    "C:\\Users\\bcast24\\Desktop\\VisaCard\\PersonReplicaExcess.sql");
            OutputStreamWriter osw = new OutputStreamWriter(fos);
            PrintWriter myOutput = new PrintWriter(osw);

            //Read
            String s2;
            while ((s2 = lnr2.readLine()) != null) {
                String[] sArr2 = s2.split(",");
                if (!list.contains(sArr2[0])) {
                    myOutput.println(s2);
                }
                int ln = lnr2.getLineNumber();
                if (ln % 10000 == 0) {
                    System.out.println(ln + ": " + new Date());
                }
            }

            lnr2.close();
            br2.close();
            fr2.close();

            myOutput.close();
            osw.close();
            fos.close();
        } catch (IOException e) {
            System.out.println("Error " + e);
            System.exit(1);
        }
        System.out.println("END");
    }

}
