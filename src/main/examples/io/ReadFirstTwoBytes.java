package io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class ReadFirstTwoBytes {

    String baseDir = "/Google Drive/java/Tutorial/src/test/resources";

    //pass the first argument as the directory name and the second one as the file name
    public static void main(String str[]) {
        System.out.println("Begin");
        ReadFirstTwoBytes rftb = new ReadFirstTwoBytes();
        File folder = new File(rftb.baseDir);

        if (folder.exists()) {
            if (folder.isDirectory()) {
                rftb.getMessageLength(folder);
            } else {
                System.out.println("The name mentioned is not a Directory");
            }
        } else {
            System.out.println("The folder is not Found");
        }
        System.out.println("End");
    }

    void getMessageLength(File dirfile) {

        try {
            FileOutputStream fos = new FileOutputStream(baseDir + File.separator + "message.txt");
            DataOutputStream dos = new DataOutputStream(fos);
            dos.writeUTF(new String(new char[]{
                    '\u0000', '\u0007'
            }) + new String(new char[]{
                    '\u0005'
            }) + new String(new char[]{
                    '\u0006'
            }) + new String(new char[]{
                    '\u0000', '\u0000'
            }) + new String(new char[]{
                    '\u0000', '\u0000'
            }));
            System.out.println("CardCommerceChannel.getMessageLength() : dos.size()" + dos.size());
            dos.close();
            fos.close();

            FileInputStream fis = new FileInputStream(baseDir + File.separator + "message.txt");
            DataInputStream dis = new DataInputStream(fis);
            byte[] b = new byte[2];
            dis.readFully(b, 0, 2);
            System.out.println("CardCommerceChannel.getMessageLength() b[0]: " + b[0]);
            System.out.println("CardCommerceChannel.getMessageLength() b[1]: " + b[1]);
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

}